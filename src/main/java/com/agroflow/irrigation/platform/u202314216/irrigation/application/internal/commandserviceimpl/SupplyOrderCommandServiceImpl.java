package com.agroflow.irrigation.platform.u202314216.irrigation.application.internal.commandserviceimpl;

import com.agroflow.irrigation.platform.u202314216.irrigation.application.commands.CreateSupplyOrderCommand;
import com.agroflow.irrigation.platform.u202314216.irrigation.application.commandservices.SupplyOrderCommandService;
import com.agroflow.irrigation.platform.u202314216.irrigation.domain.exceptions.InsufficientWaterVolumeException;
import com.agroflow.irrigation.platform.u202314216.irrigation.domain.exceptions.InvalidSupplyOrderException;
import com.agroflow.irrigation.platform.u202314216.irrigation.domain.exceptions.VolumeUnitMismatchException;
import com.agroflow.irrigation.platform.u202314216.irrigation.domain.exceptions.WaterStationNotFoundException;
import com.agroflow.irrigation.platform.u202314216.irrigation.domain.exceptions.WaterStationUnavailableException;
import com.agroflow.irrigation.platform.u202314216.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u202314216.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202314216.irrigation.domain.model.events.SupplyOrderCreatedEvent;
import com.agroflow.irrigation.platform.u202314216.irrigation.domain.repositories.SupplyOrderRepository;
import com.agroflow.irrigation.platform.u202314216.irrigation.domain.repositories.WaterStationRepository;
import com.agroflow.irrigation.platform.u202314216.shared.domain.model.valueobjects.WaterVolume;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Implementation of {@link SupplyOrderCommandService} enforcing validation precedence (400 -> 404 -> 409 -> 422),
 * transactional persistence, and synchronous domain event publication.
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
@Service
@RequiredArgsConstructor
public class SupplyOrderCommandServiceImpl implements SupplyOrderCommandService {

    private final SupplyOrderRepository supplyOrderRepository;
    private final WaterStationRepository waterStationRepository;
    private final ApplicationEventPublisher applicationEventPublisher;

    @Override
    @Transactional
    public Optional<SupplyOrder> handle(CreateSupplyOrderCommand command) {
        if (command == null) {
            throw new InvalidSupplyOrderException("error.supplyOrder.request.required");
        }

        // 1. HTTP 400 validations: volume structure, farmCode, positive volume, and non-future requestedAt
        WaterVolume requestedVolume = new WaterVolume(command.amount(), command.unit());
        SupplyOrder draftOrder = new SupplyOrder(
                command.stationId(),
                command.farmCode(),
                requestedVolume,
                command.requestedAt()
        );

        // 2. HTTP 404 validation: target station must exist
        WaterStation station = waterStationRepository.findById(command.stationId())
                .orElseThrow(() -> new WaterStationNotFoundException(command.stationId()));

        // 3. HTTP 409 validation: station must be eligible/available
        if (!station.isEligibleForSupply()) {
            throw new WaterStationUnavailableException(station.getStationCode());
        }

        // 4. HTTP 422 validations: exact unit match and sufficient available volume
        if (station.getAvailableVolume().unit() != requestedVolume.unit()) {
            throw new VolumeUnitMismatchException(station.getAvailableVolume().unit(), requestedVolume.unit());
        }
        if (requestedVolume.amount().compareTo(station.getAvailableVolume().amount()) > 0) {
            throw new InsufficientWaterVolumeException(
                    requestedVolume.amount(),
                    station.getAvailableVolume().amount()
            );
        }

        // 5. Persist valid PENDING order to obtain generated ID, then publish event within same transaction
        SupplyOrder savedOrder = supplyOrderRepository.save(draftOrder);
        SupplyOrderCreatedEvent event = savedOrder.registerCreatedEvent();
        applicationEventPublisher.publishEvent(event);
        savedOrder.clearDomainEvents();

        return Optional.of(savedOrder);
    }
}
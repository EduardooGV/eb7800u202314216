package com.agroflow.irrigation.platform.u202314216.irrigation.infrastructure.seeders;

import com.agroflow.irrigation.platform.u202314216.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202314216.irrigation.domain.repositories.WaterStationRepository;
import com.agroflow.irrigation.platform.u202314216.shared.domain.model.valueobjects.VolumeUnit;
import com.agroflow.irrigation.platform.u202314216.shared.domain.model.valueobjects.WaterVolume;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * Database seeder populating initial {@link WaterStation} records upon {@link ApplicationReadyEvent}
 * when the water stations table is empty.
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
@Component
@RequiredArgsConstructor
public class WaterStationSeeder {

    private final WaterStationRepository waterStationRepository;

    /**
     * Seeds the initial water supply stations if no records currently exist in the database.
     *
     * @param event the Spring {@link ApplicationReadyEvent} triggered once the application context is ready
     */
    @EventListener
    @Transactional
    public void onApplicationReady(ApplicationReadyEvent event) {
        if (waterStationRepository.count() > 0) {
            return;
        }

        List<WaterStation> initialStations = List.of(
                new WaterStation("AF-310001", "ICA01", new WaterVolume(new BigDecimal("75.00"), VolumeUnit.M3)),
                new WaterStation("AF-310002", "ICA02", new WaterVolume(new BigDecimal("95000.00"), VolumeUnit.L)),
                new WaterStation("AF-310003", "ICA03", new WaterVolume(new BigDecimal("0.00"), VolumeUnit.M3)),
                new WaterStation("AF-310004", "ICA04", new WaterVolume(new BigDecimal("42.75"), VolumeUnit.M3))
        );

        initialStations.forEach(waterStationRepository::save);
    }
}
package com.agroflow.irrigation.platform.u202314216.shared.domain.model.aggregates;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Base class for domain aggregate roots providing framework-independent domain event tracking.
 *
 * @param <T> the concrete aggregate root type
 * @author Eduardo Alexander Gorbeña Vargas
 */
public abstract class AbstractDomainAggregateRoot<T extends AbstractDomainAggregateRoot<T>> {

    private final transient List<Object> domainEvents = new ArrayList<>();

    /**
     * Registers a domain event to be published by the application layer.
     *
     * @param event the domain event instance
     */
    protected void registerEvent(Object event) {
        if (event != null) {
            this.domainEvents.add(event);
        }
    }

    /**
     * Returns an unmodifiable view of currently registered domain events.
     *
     * @return list of pending domain events
     */
    public List<Object> getDomainEvents() {
        return Collections.unmodifiableList(domainEvents);
    }

    /**
     * Clears all pending domain events after they have been published.
     */
    public void clearDomainEvents() {
        this.domainEvents.clear();
    }
}
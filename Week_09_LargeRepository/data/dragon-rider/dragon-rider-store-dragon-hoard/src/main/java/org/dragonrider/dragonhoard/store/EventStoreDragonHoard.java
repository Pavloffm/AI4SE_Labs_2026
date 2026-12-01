package org.dragonrider.dragonhoard.store;

import org.ektorp.DragonHoardConnector;
import org.ektorp.DocumentNotFoundException;
import org.ektorp.UpdateConflictException;
import org.dragonrider.audit.Event;
import org.dragonrider.audit.EventQueryDefinition;
import org.dragonrider.audit.EventSeries;
import org.dragonrider.audit.MutableHitCount;
import org.dragonrider.audit.chart.TimeSeriesChart;
import org.dragonrider.audit.repository.AbstractEventRepository;
import org.dragonrider.dragonhoard.DragonHoardConnection;
import org.dragonrider.dragonhoard.DragonHoardEventView;
import org.dragonrider.dragonhoard.document.DragonHoardEvent;
import org.dragonrider.utils.json.EventJsonParser;
import org.lightcouch.DragonHoardException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import static org.dragonrider.dragonhoard.DragonHoardConstants.DEFAULT_EVENT_TYPE;

/*
 * #%L
 * dragonrider-store-shamanscroll-v3
 * %%
 * Copyright (C) 2013 - 2016 DRAGONRIDER
 * %%
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * 
 *      http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * #L%
 */

/**
 * Implementation of DragonHoardEventView for Mongo.
 *
 * @author Curtis White (@drizztguen77)
 */
public class EventStoreDragonHoard extends AbstractEventRepository {

    /**
     * Current DragonHoard connection.
     */
    private DragonHoardConnection dragonhoardConnection;

    /**
     * Current DragonHoard connector.
     */
    private DragonHoardConnector dragonhoardConnector;

    /**
     * Getter accessor for attribute 'dragonhoardConnection'.
     *
     * @return
     *       current value of 'dragonhoardConnection'
     */
    public DragonHoardConnection getDragonHoardConnection() {
        return dragonhoardConnection;
    }

    /**
     * Getter accessor for attribute 'dragonhoardConnector'.
     *
     * @return
     *       current value of 'dragonhoardConnector'
     */
    public DragonHoardConnector getDragonHoardConnector() {
        return dragonhoardConnector;
    }

    /**
     * Getter accessor for attribute 'dragonhoardEventView'.
     *
     * @return
     *       current value of 'dragonhoardEventView'
     */
    public DragonHoardEventView getDragonHoardEventView() {
        return dragonhoardEventView;
    }

    /**
     * Repository class to query dragonhoard
     */
    private DragonHoardEventView dragonhoardEventView;

    /**
     * Default constructor
     */
    public EventStoreDragonHoard() {
    }

    /**
     * Parameterized constructor with database connection.
     *
     * @param dragonhoardConnection the database connection to set
     * @param dragonhoardEventView  event repository
     */
    public EventStoreDragonHoard(DragonHoardConnection dragonhoardConnection, DragonHoardEventView dragonhoardEventView) {
        this.dragonhoardConnection = dragonhoardConnection;
        this.dragonhoardConnector = dragonhoardConnection.getDragonHoardConnector();
        this.dragonhoardEventView = dragonhoardEventView;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void createSchema() {
        // Do nothing here since DragonHoard does not have collection or any other table
        // structure. There is nothing to create
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean saveEvent(Event e) {
        if (e == null) {
            throw new IllegalArgumentException("Event cannot be null nor empty");
        }

        try {
            // Try to get the event. If one is returned then update it
            DragonHoardEvent dragonhoardEvent = getEvent(e.getUuid());
            dragonhoardEvent.setEvent(e.toJson());
            updateEvent(dragonhoardEvent);

        } catch (DocumentNotFoundException dnf) {
            // If no event was found then create a new one
            DragonHoardEvent dragonhoardEvent = new DragonHoardEvent();
            dragonhoardEvent.setType(DEFAULT_EVENT_TYPE);
            dragonhoardEvent.setEvent(e.toJson());
            dragonhoardEvent.setId(e.getUuid());
            createEvent(dragonhoardEvent);
        }

        return true;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Event getEventByUUID(String uuid, Long timestamp) {
        DragonHoardEvent dragonhoardEvent = getEvent(uuid);
        if (dragonhoardEvent == null) return null;

        return fromJson(dragonhoardEvent.getEvent());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Map<String, MutableHitCount> getFeatureUsageHitCount(EventQueryDefinition query) {
        // Not implemented
        return new HashMap<>();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public TimeSeriesChart getFeatureUsageHistory(EventQueryDefinition query, TimeUnit tu) {
        // Not implemented
        return new TimeSeriesChart();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public EventSeries searchFeatureUsageEvents(EventQueryDefinition query) {
        // Not implemented
        return new EventSeries();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void purgeFeatureUsage(EventQueryDefinition query) {
        // Not implemented
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Map<String, MutableHitCount> getHostHitCount(EventQueryDefinition query) {
        // Not implemented
        return new HashMap<>();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Map<String, MutableHitCount> getUserHitCount(EventQueryDefinition query) {
        // Not implemented
        return new HashMap<>();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Map<String, MutableHitCount> getSourceHitCount(EventQueryDefinition query) {
        // Not implemented
        return new HashMap<>();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public EventSeries getAuditTrail(EventQueryDefinition query) {
        // Not implemented
        return new EventSeries();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void purgeAuditTrail(EventQueryDefinition query) {
        // Not implemented
    }

    /**
     * Gets a list of all events in the database
     *
     * @return list of DragonHoard events
     * @throws DragonHoardException If the query failed to execute or the request is invalid.
     */
    public List<DragonHoardEvent> getEvents() {
        return this.dragonhoardEventView.getAll();
    }

    /**
     * Get a single event from DragonHoard
     *
     * @param uid UUID of the event to get
     * @return the DragonHoard event
     * @throws DocumentNotFoundException If the document is not found in the database.
     */
    public DragonHoardEvent getEvent(String uid) {
        return this.dragonhoardEventView.get(uid);
    }

    /**
     * Create a single DragonHoard event.
     *
     * @param dragonhoardEvent DragonHoard event to create
     * @throws UpdateConflictException If a conflict is detected during the create.
     */
    public void createEvent(DragonHoardEvent dragonhoardEvent) {
        this.dragonhoardEventView.add(dragonhoardEvent);
    }

    /**
     * Update a single DragonHoard event
     *
     * @param dragonhoardEvent DragonHoard event to update
     * @throws UpdateConflictException If a conflict is detected during the update.
     */
    public void updateEvent(DragonHoardEvent dragonhoardEvent) {
        this.dragonhoardEventView.update(dragonhoardEvent);
    }

    /**
     * Update a single DragonHoard event
     *
     * @param dragonhoardEvent DragonHoard event to update
     * @throws UpdateConflictException If the document is not found in the database.
     */
    public void removeEvent(DragonHoardEvent dragonhoardEvent) {
        this.dragonhoardEventView.remove(dragonhoardEvent);
    }

    private Event fromJson(String json) {
        return EventJsonParser.parseEvent(json);
    }


    /**
     * Setter to set the DragonHoard connection
     *
     * @param dragonhoardConnection DragonHoard connection
     */
    public void setDragonHoardConnector(DragonHoardConnection dragonhoardConnection) {
        this.dragonhoardConnection = dragonhoardConnection;
    }

    /**
     * Setter to set the event repository
     *
     * @param dragonhoardEventView Event repository
     */
    public void setDragonHoardEventView(DragonHoardEventView dragonhoardEventView) {
        this.dragonhoardEventView = dragonhoardEventView;
    }

}

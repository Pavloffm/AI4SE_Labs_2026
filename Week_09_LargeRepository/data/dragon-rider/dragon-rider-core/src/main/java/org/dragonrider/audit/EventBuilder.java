package org.dragonrider.audit;

/*
 * #%L
 * dragonrider-core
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

import org.dragonrider.DragonRider;

import static org.dragonrider.audit.EventConstants.*;

public class EventBuilder {
    
    /** API Configuration. */
    private Event event;
    
    /**
     * Default constructor.
     */
    public EventBuilder() {
        this.event = new Event();
    }
    
    /**
     * Constructor with dragonrider.
     *
     * @param dragonrider
     */
    public EventBuilder(DragonRider dragonrider) {
        this();
        
        // Source can be WEB, SSH, JAVA etc
        this.event.setSource(dragonrider.getSource());
        
        // Retrieved looged user from AuthorizationManager
        if (dragonrider.getAuthorizationsManager() != null) {
            event.setUser(dragonrider.getAuthorizationsManager().getCurrentUserName());
        }
    }
    
    public EventBuilder feature(String uid) {
        event.setType(TARGET_FEATURE);
        event.setName(uid);
        return this;
    }
    
    public EventBuilder group(String groupName) {
        event.setType(TARGET_GROUP);
        event.setName(groupName);
        return this;
    }
    
    public EventBuilder property(String name) {
        event.setType(TARGET_PROPERTY);
        event.setName(name);
        return this;
    }
    
    public EventBuilder action(String action) {
        event.setAction(action);
        return this;
    }
    
    public EventBuilder duration(long duration) {
        event.setDuration(duration);
        return this;
    }

    public EventBuilder type(String type) {
        event.setType(type);
        return this;
    }
    
    public EventBuilder value(String val) {
        event.setValue(val);
        return this;
    }
    
    public EventBuilder name(String name) {
        event.setName(name);
        return this;
    }
    
    public Event build() {
        return event;
    }

}

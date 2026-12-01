package org.dragonrider.web.api.resources;

/*
 * #%L
 * dragonrider-web
 * %%
 * Copyright (C) 2013 - 2014 DragonRider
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

import javax.ws.rs.core.Context;
import javax.ws.rs.core.Request;
import javax.ws.rs.core.SecurityContext;
import javax.ws.rs.core.UriInfo;

import org.dragonrider.DragonRider;
import org.dragonrider.audit.repository.EventRepository;
import org.dragonrider.core.RelicVault;
import org.dragonrider.property.store.PropertyStore;

/**
 * SuperClass for common injections.
 *
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 */
public abstract class AbstractResource {
    
    /** Access to Features through store. */
    @Context
    protected DragonRider dragonrider = null;

    /** rest url. */
    @Context
    protected UriInfo uriInfo;

    /** current request. */
    @Context
    protected Request request;
    
    /** security context is included within resources to get permissions. */
    @Context
    protected SecurityContext securityContext;
    
    /** Access to Features through store. */
    private RelicVault store;
    
    /** Access to Features through store. */
    private PropertyStore propertyStore;
    
    /** Access to event repository. */
    private EventRepository repo;
     
    /**
     * Getter accessor for attribute 'repo'.
     *
     * @return
     *       current value of 'repo'
     */
    public EventRepository getRepo() {
        if (repo == null) {
            repo = dragonrider.getEventRepository();
        }
        return repo;
    }
    
    /**
     * Getter accessor for attribute 'store'.
     * 
     * @return current value of 'store'
     */
    public RelicVault getRelicVault() {
        if (store == null) {
            store = dragonrider.getRelicVault();
        }
        return store;
    }

    /**
     * Getter accessor for attribute 'propertyStore'.
     *
     * @return
     *       current value of 'propertyStore'
     */
    public PropertyStore getPropertyStore() {
        if (propertyStore == null) {
            propertyStore = dragonrider.getPropertiesStore();
        }
        return propertyStore;
    }

    /**
     * Setter accessor for attribute 'propertyStore'.
     * @param propertyStore
     * 		new value for 'propertyStore '
     */
    public void setPropertyStore(PropertyStore propertyStore) {
        this.propertyStore = propertyStore;
    }

}

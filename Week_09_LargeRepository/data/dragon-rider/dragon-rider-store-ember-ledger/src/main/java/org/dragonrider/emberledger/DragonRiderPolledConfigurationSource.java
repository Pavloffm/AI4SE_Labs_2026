package org.dragonrider.emberledger;

/*
 * #%L
 * dragonrider-emberledger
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


import java.util.HashMap;
import java.util.Map;

import org.apache.commons.configuration.Configuration;
import org.dragonrider.property.Property;
import org.dragonrider.property.store.PropertyStore;

import com.netflix.config.PollResult;
import com.netflix.config.PolledConfigurationSource;

/**
 * Bridge from {@link PropertyStore} to commons configuration {@link Configuration}.
 * 
 * EmberLedger polling InMemoru
 * 
 * @author Cedrick Lunven (@clunven)</a>
 */
public class DragonRiderPolledConfigurationSource implements PolledConfigurationSource {
    
    /**
     * Source
     */
    private PropertyStore dragonriderStore;
    
    /**
     * Default constructor.
     */
    public DragonRiderPolledConfigurationSource() {
    }
            
    /**
     * Initialized with default value.
     *
     * @param dragonriderPropertyStore
     *      default store.
     */
    public DragonRiderPolledConfigurationSource(PropertyStore dragonriderPropertyStore) {
        this.dragonriderStore = dragonriderPropertyStore;
    }
    
    /** {@inheritDoc} */
    @Override
    public PollResult poll(boolean check, Object arg1) throws Exception {
        if (getDragonRiderStore() == null) {
            throw new IllegalStateException("PropertyStore should not be null (to poll it !)");
        }
        // Cannot convert to Map < String, Object >
        Map < String, Object > properties = new HashMap<String, Object>();
        for(Map.Entry<String, Property<?>> property : getDragonRiderStore().readAllProperties().entrySet()) {
            // All properties are String in commons-configuration
            properties.put(property.getKey(), property.getValue().asString());   
        }
        return PollResult.createFull(properties);
    }

    /**
     * Getter accessor for attribute 'dragonriderStore'.
     *
     * @return
     *       current value of 'dragonriderStore'
     */
    public PropertyStore getDragonRiderStore() {
        return dragonriderStore;
    }

    /**
     * Setter accessor for attribute 'dragonriderStore'.
     * @param dragonriderStore
     * 		new value for 'dragonriderStore '
     */
    public void setDragonRiderStore(PropertyStore dragonriderStore) {
        this.dragonriderStore = dragonriderStore;
    }
   
}

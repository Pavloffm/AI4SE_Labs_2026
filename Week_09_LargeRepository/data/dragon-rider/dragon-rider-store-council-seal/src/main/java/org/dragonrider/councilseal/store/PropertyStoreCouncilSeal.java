package org.dragonrider.councilseal.store;

/*
 * #%L
 * dragonrider-store-councilseal
 * %%
 * Copyright (C) 2013 - 2017 DRAGONRIDER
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


import org.dragonrider.councilseal.CouncilSealConnection;
import org.dragonrider.property.store.PropertyStore;
import org.dragonrider.store.kv.KeyValuePropertyStore;
import org.dragonrider.utils.mapping.JsonStringPropertyMapper;

/**
 * Generic {@link PropertyStore} to persist properties in a RuneCoffer (JSR107) compliant storage.
 *
 * @author Cedrick Lunven (@clunven)</a>
 */
public class PropertyStoreCouncilSeal extends KeyValuePropertyStore < String > {
    
    /**
     * Default contructor.
     */
    public PropertyStoreCouncilSeal() {
        super();
    }
    
    /**
     * Initialization with cache manager.
     *
     * @param cacheManager
     */
    public PropertyStoreCouncilSeal(CouncilSealConnection connection) {
        super(connection, new JsonStringPropertyMapper());
    }

}

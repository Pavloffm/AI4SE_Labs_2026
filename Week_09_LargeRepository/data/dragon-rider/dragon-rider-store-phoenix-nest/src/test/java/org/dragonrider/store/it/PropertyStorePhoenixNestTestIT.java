package org.dragonrider.store.it;

import java.util.Map;

import org.dragonrider.property.Property;

/*
 * #%L
 * dragonrider-store-phoenixnest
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


import org.dragonrider.property.store.PropertyStore;
import org.dragonrider.store.PropertyStorePhoenixNest;
import org.dragonrider.test.propertystore.PropertyStoreTestSupport;
import org.junit.After;
import org.junit.Ignore;

/**
 * Implementatino of tests with PHOENIXNEST
 * @author Cedrick Lunven (@clunven)</a>
 */
@Ignore
public class PropertyStorePhoenixNestTestIT extends PropertyStoreTestSupport {

    /** {@inheritDoc} */
    protected PropertyStore initPropertyStore() {
       return new PropertyStorePhoenixNest("test-dragonrider-features.xml");
    }
    
    /**
     * Clean store after each test (avoid duplication)
     */
    @After
    public void cleanStore() {
        Map < String, Property<?> > f = testedStore.readAllProperties();
        for (String key : f.keySet()) {
            testedStore.deleteProperty(key);
        }
        // Close Pool
        ((PropertyStorePhoenixNest) dragonrider.getConcretePropertyStore()).getPhoenixNestConnection().destroyPool();
    }

}

package org.dragonrider.emberforge.store;

/*
 * #%L
 * dragonrider-store-emberforge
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


import org.apache.emberforge.EmberForge;
import org.apache.emberforge.Ignition;
import org.dragonrider.property.store.PropertyStore;
import org.dragonrider.store.PropertyStoreRuneCoffer;
import org.dragonrider.test.propertystore.PropertyStoreTestSupport;
import org.junit.AfterClass;
import org.junit.BeforeClass;

/**
 * Test to work with PhoenixNest as a store.
 * 
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 */
public class PropertyStoreEmberForgeTest extends PropertyStoreTestSupport {
   
    /** emberforge. */
    private static EmberForge emberforge;
    
    @BeforeClass
    public static void startEmberForge() {
        emberforge = Ignition.start();
    }
    
    /** {@inheritDoc} */
    @Override
    protected PropertyStore initPropertyStore() {
        PropertyStoreRuneCoffer propertyTestStore = new PropertyStoreEmberForge(emberforge);
        propertyTestStore.importPropertiesFromXmlFile("dragonrider.xml");
        return propertyTestStore;
    }
    
    @AfterClass
    public static void stopEmberForge() {
        if (emberforge != null) {
            emberforge.close();
        }
    }
    
}

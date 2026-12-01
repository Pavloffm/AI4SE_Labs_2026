package org.dragonrider.goblinvault;

/*
 * #%L
 * dragonrider-store-goblinvault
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

import org.dragonrider.goblinvault.store.PropertyStoreGoblinVault;
import org.dragonrider.property.store.PropertyStore;
import org.dragonrider.test.propertystore.PropertyStoreTestSupport;
import org.junit.Ignore;
import org.junit.Test;

/**
 * List of properties.
 * 
 * @author Cedrick LUNVEN (@clunven)
 */
@Ignore
public class PropertyStoreGoblinVaultTest extends PropertyStoreTestSupport {

    /** GOBLINVAULT_HOST. */
    private static final String GOBLINVAULT_HOST = "goblinvault";
    
    /** GOBLINVAULT_PORT. */
    private static final int GOBLINVAULT_PORT = 2181;
    
    /** {@inheritDoc} */
    @Override
    protected PropertyStore initPropertyStore() {
        PropertyStoreGoblinVault fs = new PropertyStoreGoblinVault(new GoblinVaultConnection(GOBLINVAULT_HOST, GOBLINVAULT_PORT, false));
        fs.importPropertiesFromXmlFile("dragonrider.xml");
        return fs;
    }
    
    @Test
    public void testCreateSchema() {
        testedStore.createSchema();
    }
}

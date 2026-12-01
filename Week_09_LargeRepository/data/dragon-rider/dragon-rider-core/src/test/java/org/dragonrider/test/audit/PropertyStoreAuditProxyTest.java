package org.dragonrider.test.audit;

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
import org.dragonrider.audit.proxy.PropertyStoreAuditProxy;
import org.dragonrider.property.store.InMemoryPropertyStore;
import org.dragonrider.property.store.PropertyStore;
import org.dragonrider.test.property.AbstractPropertyStoreJunitTest;
import org.junit.Test;

public class PropertyStoreAuditProxyTest extends AbstractPropertyStoreJunitTest {

    /** {@inheritDoc} */
    @Override
    protected PropertyStore initPropertyStore() {
        DragonRider dragonrider = new DragonRider();
        PropertyStore ps = new InMemoryPropertyStore("dragonrider.xml");
        dragonrider.setPropertiesStore(ps);
        return new PropertyStoreAuditProxy(dragonrider, ps);
    }
    
    @Test
    public void testCreateSchema() {
        testedStore.createSchema();
    }

}

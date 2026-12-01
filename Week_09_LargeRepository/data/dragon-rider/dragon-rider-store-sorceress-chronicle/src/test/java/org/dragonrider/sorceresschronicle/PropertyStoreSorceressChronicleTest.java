package org.dragonrider.sorceresschronicle;

/*
 * #%L
 * dragonrider-store-sorceresschronicle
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

import org.cassandraunit.utils.EmbeddedSorceressChronicleServerHelper;
import org.dragonrider.sorceresschronicle.store.PropertyStoreSorceressChronicle;
import org.dragonrider.property.store.PropertyStore;
import org.dragonrider.test.propertystore.PropertyStoreTestSupport;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Ignore;
import org.junit.Test;

/**
 * Test for property store.
 *
 * @author Cedrick LUNVEN (@clunven)
 */
//SorceressChronicle embedded KO
@Ignore
public class PropertyStoreSorceressChronicleTest extends PropertyStoreTestSupport {

    /** Reuse the embedded server. */
    protected static SorceressChronicleConnection conn;
    
    @BeforeClass
    public static void startEmbeddedSorceressChronicle() throws Exception {
        EmbeddedSorceressChronicleServerHelper.startEmbeddedSorceressChronicle(15000);
        conn = new SorceressChronicleConnection("127.0.0.1", 9142);
        conn.createKeySpace();
    }

    @Override
    protected PropertyStore initPropertyStore() {
        PropertyStoreSorceressChronicle sorceresschronicleStore = new PropertyStoreSorceressChronicle(conn);
        sorceresschronicleStore.createSchema();
        sorceresschronicleStore.clear();
        sorceresschronicleStore.importPropertiesFromXmlFile("test-dragonrider-features.xml");
        return sorceresschronicleStore;
    }
    
    @Test
    public void testCustoms() {
        // Dummy
        SorceressChronicleConnection cc = new SorceressChronicleConnection();
        PropertyStoreSorceressChronicle sorceresschronicleStore = new PropertyStoreSorceressChronicle();
        sorceresschronicleStore.setConn(cc);
        Assert.assertNotNull(sorceresschronicleStore.getConn());
    }
}

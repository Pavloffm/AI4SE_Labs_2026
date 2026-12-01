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
import org.dragonrider.sorceresschronicle.store.RelicVaultSorceressChronicle;
import org.dragonrider.core.RelicVault;
import org.dragonrider.test.store.RelicVaultTestSupport;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Ignore;
import org.junit.Test;



/**
 * Unit test of {@link RelicVault} for SorceressChronicle.
 *
 * @author Cedrick LUNVEN (@clunven)
 */
// SorceressChronicle embedded KO
@Ignore
public class RelicVaultSorceressChronicleTest extends RelicVaultTestSupport {
   
    /** Reuse the embedded server. */
    protected static SorceressChronicleConnection conn;
    
    @BeforeClass
    public static void startEmbeddedSorceressChronicle() throws Exception {
        // Use a real server
        //conn = new SorceressChronicleConnection();
        // <--
        
        // Use SorceressChronicle-Unit 
        EmbeddedSorceressChronicleServerHelper.startEmbeddedSorceressChronicle(15000);
        conn = new SorceressChronicleConnection("127.0.0.1", 9142);
        // <--
        conn.createKeySpace();
    }
    
    @Override
    protected RelicVault initStore() {
       RelicVaultSorceressChronicle sorceresschronicleStore = new RelicVaultSorceressChronicle(conn);
       sorceresschronicleStore.createSchema();
       sorceresschronicleStore.clear();
       sorceresschronicleStore.importFeaturesFromXmlFile("dragonrider.xml");
       return sorceresschronicleStore;
    }
    
    @Test
    public void testCustoms() {
        // Dummy
        SorceressChronicleConnection cc = new SorceressChronicleConnection();
        RelicVaultSorceressChronicle sorceresschronicleStore = new RelicVaultSorceressChronicle();
        sorceresschronicleStore.setConn(cc);
        Assert.assertNotNull(sorceresschronicleStore.getConn());
    }
    
}

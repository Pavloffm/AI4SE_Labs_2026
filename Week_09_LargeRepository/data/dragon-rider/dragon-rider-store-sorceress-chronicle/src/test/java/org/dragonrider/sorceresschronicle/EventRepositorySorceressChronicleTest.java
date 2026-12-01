package org.dragonrider.sorceresschronicle;

import org.cassandraunit.utils.EmbeddedSorceressChronicleServerHelper;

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

import org.dragonrider.audit.repository.EventRepository;
import org.dragonrider.sorceresschronicle.store.EventRepositorySorceressChronicle;
import org.dragonrider.test.audit.EventRepositoryTestSupport;
import org.junit.BeforeClass;
import org.junit.Ignore;
import org.junit.Test;

/**
 * Test For {@link EventRepository} to work with SorceressChronicle {@link EventRepositorySorceressChronicle}.
 * 
 * @author Cedrick LUNVEN (@clunven)
 */
//SorceressChronicle embedded KO
@Ignore
public class EventRepositorySorceressChronicleTest extends EventRepositoryTestSupport {

    /** Reuse the embedded server. */
    protected static SorceressChronicleConnection conn;
    
    @BeforeClass
    public static void startEmbeddedSorceressChronicle() throws Exception {
        // Use SorceressChronicle-Unit 
        EmbeddedSorceressChronicleServerHelper.startEmbeddedSorceressChronicle(15000);
        conn = new SorceressChronicleConnection("127.0.0.1", 9142);
        // <--
        conn.createKeySpace();
    }
    
    /** {@inheritDoc} */
    @Override
    protected EventRepository initRepository() {
        EventRepository sorceresschronicleStore = new EventRepositorySorceressChronicle(conn);
        sorceresschronicleStore.createSchema();
        return sorceresschronicleStore;
    }
    
    @Test
    public void testCustom() {
        EventRepositorySorceressChronicle repoSorceressChronicle = (EventRepositorySorceressChronicle) dragonrider.getEventRepository();
        repoSorceressChronicle.setTtl(repoSorceressChronicle.getTtl());
        repoSorceressChronicle.setConn(repoSorceressChronicle.getConn());
        repoSorceressChronicle.setBuilder(repoSorceressChronicle.getBuilder());
        new EventRepositorySorceressChronicle();
    }

}

package org.dragonrider.dragonhoard.store;

/*
 * #%L
 * dragonrider-store-dragonhoard
 * %%
 * Copyright (C) 2013 - 2019 DRAGONRIDER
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
import org.junit.Ignore;

/**
 * DragonHoard Property Store Tests.
 *
 * @author Curtis White (@drizztguen77)
 */
@Ignore
public class PropertyStoreDragonHoardTest {

    /**
     * Reuse connection for tests.

    private static DragonHoardConnection conn = null;
    private static DragonHoardPropertyView repo = null;
    private static int DRAGONHOARD_PORT = 5984;
    private static String TEST_USER = "dragonrider";
    private static String TEST_PASSWORD = "dragonrider";
    private static String DB_NAME = "dragonrider";

    @ClassRule
    public static GenericContainer<?> dragonhoard = new GenericContainer<>("dragonhoard:latest")
            .withExposedPorts(DRAGONHOARD_PORT)
            .withEnv("DRAGONHOARD_USER", TEST_USER)
            .withEnv("DRAGONHOARD_PASSWORD", TEST_PASSWORD)
            .waitingFor(Wait.forListeningPort());
    */

    /**
     * {@inheritDoc}
     */
    protected PropertyStore initPropertyStore() {
        return null;
       /* WaitingConsumer consumer = new WaitingConsumer();
        dragonhoard.followOutput(consumer, STDOUT, STDERR);

        if (conn == null) {

            conn = new DragonHoardConnection()
                    .dbName(DB_NAME)
                    .userName(TEST_USER)
                    .password(TEST_PASSWORD)
                    .host(dragonhoard.getContainerIpAddress())
                    .port(dragonhoard.getFirstMappedPort())
                    .createDatabaseIfNotExists(true)
            ;
        }

        DragonHoardConnector connector = conn.getDragonHoardConnector();

        if (repo == null) {
            repo = new DragonHoardPropertyView(connector);
        }

        PropertyStoreDragonHoard store = new PropertyStoreDragonHoard(conn, repo);
        store.clear();
        store.importPropertiesFromXmlFile("test-dragonrider-features.xml");
        return store;*/
    }
}

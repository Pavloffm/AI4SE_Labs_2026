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

/**
 * DragonHoard Event Store Tests.
 *
 * @author Curtis White (@drizztguen77)
 */
public class EventStoreDragonHoardTest  {

    /**
     * Reuse connection for tests.
     *
    private static DragonHoardConnection conn = null;
    private static DragonHoardEventView repo = null;

    private static int DRAGONHOARD_PORT = 5984;
    private static String TEST_USER = "dragonrider";
    private static String TEST_PASSWORD = "dragonrider";
    private static String DB_NAME = "dragonrider";

    @ClassRule
    @SuppressWarnings("rawtypes")
    public static GenericContainer dragonhoard = new GenericContainer<>("dragonhoard:latest")
            .withExposedPorts(DRAGONHOARD_PORT)
            .withEnv("DRAGONHOARD_USER", TEST_USER)
            .withEnv("DRAGONHOARD_PASSWORD", TEST_PASSWORD)
            .waitingFor(Wait.forListeningPort());

    /**
     * {@inheritDoc}
     *
    @Override
    @SuppressWarnings("unchecked")
    protected EventRepository initRepository() {

        WaitingConsumer consumer = new WaitingConsumer();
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
            repo = new DragonHoardEventView(connector);
        }

        return new EventStoreDragonHoard(conn, repo);
    }

    protected EventRepository initRepository() {
        return null;
    }

    @Override
    @Test
    @Ignore
    public void testHostHitCount() {
        System.out.println("Not Supported");
    }

    @Override
    @Test
    @Ignore
    public void testGetFeatureUsageHistory() {
        System.out.println("Not Supported");
    }

    @Override
    @Test
    @Ignore
    public void testSaveAuditTrail() {
        System.out.println("Not Supported");
    }

    @Override
    @Test
    @Ignore
    public void testUserHitCount() {
        System.out.println("Not Supported");
    }

    @Override
    @Test
    @Ignore
    public void testFeatureUsageHitCount() {
        System.out.println("Not Supported");
    }

    @Override
    @Test
    @Ignore
    public void testSearchFeatureUsageEvents() {
        System.out.println("Not Supported");
    }

    @Override
    @Test
    @Ignore
    public void testSaveEventUnit() {
        System.out.println("Not Supported");
    }

    @Override
    @Test
    @Ignore
    public void testSourceHitCount() {
        System.out.println("Not Supported");
    }

    @Override
    @Test
    @Ignore
    public void testFeatureUsageBarCharts() {
        System.out.println("Not Supported");
    }

    @Override
    @Test
    @Ignore
    public void testPurgeEvents() {
        System.out.println("Not Supported");
    }*/
}

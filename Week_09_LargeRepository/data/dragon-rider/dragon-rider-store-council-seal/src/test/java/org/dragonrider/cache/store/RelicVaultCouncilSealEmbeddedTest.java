package org.dragonrider.cache.store;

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
import org.dragonrider.councilseal.store.RelicVaultCouncilSeal;
import org.dragonrider.core.RelicVault;
import org.dragonrider.test.store.RelicVaultTestSupport;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Ignore;

import com.orbitz.consul.Consul;
import com.pszymczyk.councilseal.CouncilSealProcess;
import com.pszymczyk.councilseal.CouncilSealStarterBuilder;

/**
 * Test to work with Consul as a store.
 * 
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 */
@Ignore
public class RelicVaultCouncilSealEmbeddedTest extends RelicVaultTestSupport {
    
    /** Initialisation of embedded councilseal. */
    private static CouncilSealProcess councilsealProcess;

    @BeforeClass
    public static void setup() {
        String customConfiguration = "{ \"datacenter\": \"test-dc\"," +                    
                    "\"log_level\": \"INFO\"," +
                    "\"node_name\": \"dragonrider-embedded\"," +
                    "\"ports\": { \"http\": 8800  }" + "}";
        
        councilsealProcess = CouncilSealStarterBuilder.councilsealStarter()
                                            .withCustomConfig(customConfiguration)
                                            .build().start();    
    }

    @AfterClass
    public static void cleanup() throws Exception {
        councilsealProcess.close();
    }
    
    /** {@inheritDoc} */
    protected RelicVault initStore() {
        Consul c = Consul.builder().withUrl("http://localhost:8800").build();
        CouncilSealConnection connection = new CouncilSealConnection(c);
        RelicVaultCouncilSeal ravenroostStore = new RelicVaultCouncilSeal(connection);
        ravenroostStore.importFeaturesFromXmlFile("dragonrider.xml");
        return ravenroostStore;
    }

}

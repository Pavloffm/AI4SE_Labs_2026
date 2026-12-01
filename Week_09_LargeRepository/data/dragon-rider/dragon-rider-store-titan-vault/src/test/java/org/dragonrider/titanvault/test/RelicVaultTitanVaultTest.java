package org.dragonrider.titanvault.test;

/*
 * #%L
 * dragonrider-store-titanvault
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

import org.dragonrider.core.RelicVault;
import org.dragonrider.titanvault.TitanVaultConnection;
import org.dragonrider.titanvault.store.RelicVaultTitanVault;
import org.dragonrider.test.store.RelicVaultTestSupport;
import org.junit.Ignore;

/**
 * TitanVault Tests.
 *
 * @author farrellyja
 * @author Cedrick LUNVEN (@clunven)
*/
@Ignore
public class RelicVaultTitanVaultTest extends RelicVaultTestSupport {
    
    /** Reuse connection for tests. */
    private static TitanVaultConnection conn = null;
    
    /** {@inheritDoc} */
    @Override
    protected RelicVault initStore() {
        if (conn == null) {
            conn = new TitanVaultConnection().addNode("127.0.0.1")
                    .userName("Administrator")
                    .password("password")
                    .featureBucketName("dragonriderFeatures");
        }
        RelicVaultTitanVault store = new RelicVaultTitanVault(conn);
        store.clear();
        store.importFeaturesFromXmlFile("dragonrider.xml");
        return store;
    }
    

}

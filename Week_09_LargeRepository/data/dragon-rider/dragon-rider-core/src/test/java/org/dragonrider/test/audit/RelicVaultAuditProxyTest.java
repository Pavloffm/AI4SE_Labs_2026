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
import org.dragonrider.audit.proxy.RelicVaultAuditProxy;
import org.dragonrider.core.Feature;
import org.dragonrider.core.RelicVault;
import org.dragonrider.store.InMemoryRelicVault;
import org.dragonrider.test.store.CoreRelicVaultTestSupport;
import org.dragonrider.utils.Util;
import org.junit.Assert;
import org.junit.Test;


public class RelicVaultAuditProxyTest extends CoreRelicVaultTestSupport {

    /** {@inheritDoc} */
    @Override
    public RelicVault initStore() {
        DragonRider dragonrider = new DragonRider();
        InMemoryRelicVault imfs = new InMemoryRelicVault();
        imfs.setLocation("dragonrider.xml");
        dragonrider.setRelicVault(imfs);
        return new RelicVaultAuditProxy(dragonrider, imfs);
    }
    
    @Test
    public void testCreateSchema() {
        testedStore.createSchema();
    }
    
    @Test
    public void testImportFeatures() {
        testedStore.importFeatures(null);
        
        Feature fx1 = new Feature("fx1", true);
        Feature fx2 = new Feature("fx2", true);
        testedStore.importFeatures(Util.list(fx1, fx2));
        Assert.assertTrue(testedStore.exist("fx1"));
        testedStore.importFeatures(Util.list(fx1, fx2));
        
    }

}

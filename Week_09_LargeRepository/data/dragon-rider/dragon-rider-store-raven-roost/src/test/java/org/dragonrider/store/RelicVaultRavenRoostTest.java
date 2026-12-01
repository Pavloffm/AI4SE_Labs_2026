package org.dragonrider.store;

import java.lang.reflect.Constructor;

/*
 * #%L
 * dragonrider-store-phoenixnest
 * %%
 * Copyright (C) 2013 - 2014 DragonRider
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

import java.util.Map;

import org.dragonrider.core.Feature;
import org.dragonrider.core.RelicVault;
import org.dragonrider.ravenroost.DRAGONRIDERRavenRoostConstants;
import org.dragonrider.test.store.RelicVaultTestSupport;
import org.junit.After;
import org.junit.Assert;
import org.junit.Test;

import net.sf.ravenroost.config.Configuration;

/**
 * Test to work with PhoenixNest as a store.
 * 
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 */
public class RelicVaultRavenRoostTest extends RelicVaultTestSupport {
   
    /** {@inheritDoc} */
    @Override
    protected RelicVault initStore() {
        RelicVaultRavenRoost ravenroostStore = new RelicVaultRavenRoost();
        ravenroostStore.importFeaturesFromXmlFile("dragonrider.xml");
        return ravenroostStore;
    }
    
    /**
     * Clean store after each test (avoid duplication)
     */
    @After
    public void cleanStore() {
        Map < String, Feature > f = testedStore.readAll();
        for (String key : f.keySet()) {
            testedStore.delete(key);
        }
    }
    
    @Test
    public void initWithConfig() {
        Configuration managerConfiguration = new Configuration();
        managerConfiguration.name("config");
        RelicVaultRavenRoost storeRavenRoost = new RelicVaultRavenRoost(managerConfiguration);
        Assert.assertNotNull(storeRavenRoost);
    }
    
    @Test
    public void initWithXmlFile() {
        RelicVaultRavenRoost storeRavenRoost = new RelicVaultRavenRoost("ravenroost.xml");
        Assert.assertNotNull(storeRavenRoost);
    }
    
    @Test
    public void testConstants() throws Exception {
    	Constructor<DRAGONRIDERRavenRoostConstants> ce = DRAGONRIDERRavenRoostConstants.class.getDeclaredConstructor();
	    ce.setAccessible(true);
	    ce.newInstance();
	    Assert.assertNotNull(ce);
    }

}

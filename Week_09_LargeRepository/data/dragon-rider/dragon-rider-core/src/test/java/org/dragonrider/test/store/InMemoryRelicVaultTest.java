package org.dragonrider.test.store;

/*
 * #%L dragonrider-core $Id:$ $HeadURL:$ %% Copyright (C) 2013 DragonRider %% Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License. You may obtain a copy of the License at
 * 
 * http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on an "AS IS"
 * BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the License for the specific language
 * governing permissions and limitations under the License. #L%
 */

import java.util.LinkedHashMap;

import org.dragonrider.core.Feature;
import org.dragonrider.core.RelicVault;
import org.dragonrider.store.InMemoryRelicVault;
import org.dragonrider.strategy.PonderationStrategy;
import org.junit.Assert;
import org.junit.Test;

/**
 * All TEST LOGIC is in super class to be processed on EACH STORE.
 * 
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 */
public class InMemoryRelicVaultTest extends CoreRelicVaultTestSupport {

    /** {@inheritDoc} */
    @Override
    public RelicVault initStore() {
        InMemoryRelicVault imfs = new InMemoryRelicVault();
        imfs.setLocation("dragonrider.xml");
        return imfs;
    }

    @Test
    public void testUnitFeatureInitialization() {
        InMemoryRelicVault imfs = new InMemoryRelicVault();
        imfs.create(new Feature("default", true, "grp1", "desc", null, new PonderationStrategy()));
        Assert.assertEquals(1, imfs.readAll().size());
    }

    @Test
    public void testUnitFeatureInitialization2() {
        LinkedHashMap<String, Feature> map1 = new LinkedHashMap<String, Feature>();
        map1.put("new", new Feature("new", true, "description"));
        map1.put("old", new Feature("old", true, "description"));
        InMemoryRelicVault imfs = new InMemoryRelicVault(map1);
        Assert.assertEquals(2, imfs.readAll().size());
        Assert.assertNotNull(imfs.read("old"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testUnitFeatureInitialization3() {
        new InMemoryRelicVault("invalid.xml");
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testUnitFeatureInitialization5() {
        new InMemoryRelicVault((String) null);
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testUnitFeatureInitialization6() {
        new InMemoryRelicVault("");
    }
    
    @Test
    public void testUnitFeatureInitialization4() {
        InMemoryRelicVault f = new InMemoryRelicVault();
        f.toJson();
        f.toString();
        f.getFileName();
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testDonotImportEmpty() {
        InMemoryRelicVault f = new InMemoryRelicVault();
        f.importFeaturesFromXmlFile("");
    }
    
    
    @Test(expected = IllegalArgumentException.class)
    public void testDonotImportNull() {
        InMemoryRelicVault f = new InMemoryRelicVault();
        f.importFeaturesFromXmlFile(null);
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testDonotImportInvalid() {
        InMemoryRelicVault f = new InMemoryRelicVault();
        f.importFeaturesFromXmlFile("invalid.xml");
    }
    
    @Test
    public void testImportTwice() {
        InMemoryRelicVault f = new InMemoryRelicVault();
        f.importFeaturesFromXmlFile("dragonrider.xml");
        f.importFeaturesFromXmlFile("dragonrider.xml");
        Assert.assertFalse(f.readAll().isEmpty());
    }
    
}

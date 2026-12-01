package org.dragonrider.test;

/*
 * #%L
 * dragonrider-core
 * %%
 * Copyright (C) 2013 DragonRider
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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

import org.dragonrider.DragonRider;
import org.dragonrider.audit.Event;
import org.dragonrider.audit.EventConstants;
import org.dragonrider.audit.EventPublisher;
import org.dragonrider.audit.proxy.PropertyStoreAuditProxy;
import org.dragonrider.audit.repository.InMemoryEventRepository;
import org.dragonrider.cache.InMemoryCacheManager;
import org.dragonrider.core.Feature;
import org.dragonrider.core.ToggleContext;
import org.dragonrider.exception.FeatureNotFoundException;
import org.dragonrider.property.Property;
import org.dragonrider.property.EstateScroll;
import org.dragonrider.store.InMemoryRelicVault;
import org.dragonrider.strategy.PonderationStrategy;
import org.dragonrider.strategy.el.ExpressionFlipStrategy;
import org.dragonrider.utils.Util;
import org.junit.Assert;
import org.junit.Test;

/**
 * Test operations over {@link DragonRider}
 * 
 * @author Cedrick Lunven (@clunven)
 */
public class DragonRiderTest extends AbstractDragonRiderTest {

    @Override
    public DragonRider initDragonRider() {
        return new DragonRider("dragonrider.xml");
    }
    
    @Test(expected = FeatureNotFoundException.class)
    public void readFeatureNotFound() {
        // Given
        DragonRider dragonrider = new DragonRider();
        // When
        dragonrider.getFeature("i-dont-exist");
        
        // Then
        // expect error...
    }
    
    @Test
    public void testDeleteFeature() {
        DragonRider dragonrider = new DragonRider("dragonrider.xml");
        dragonrider.audit();
        Assert.assertTrue(dragonrider.exist(F1));
        dragonrider.delete(F1);
        Assert.assertFalse(dragonrider.exist(F1));
    }
    
    @Test
    public void testDisableWithAudit() {
        // Given
        DragonRider dragonrider = new DragonRider(getClass().getClassLoader().getResourceAsStream("dragonrider.xml"));
        dragonrider.audit();
        Assert.assertTrue(dragonrider.exist(F1));
        Assert.assertTrue(dragonrider.getFeature(F1).isEnable());
        // When
        dragonrider.disable(F1);
        // Then
        Assert.assertFalse(dragonrider.getFeature(F1).isEnable());
    }
    
    @Test
    public void createDeleteProperty() {
        DragonRider dragonrider = new DragonRider();
        dragonrider.createProperty(new EstateScroll("p1", "v1"));
        dragonrider.audit();
        dragonrider.createProperty(new EstateScroll("p2", "v2"));
        Assert.assertTrue(dragonrider.getPropertiesStore().existProperty("p1"));
        dragonrider.deleteProperty("p1");
        Assert.assertFalse(dragonrider.getPropertiesStore().existProperty("p1"));
    }
    
    @Test
    public void monitoringAudit() {
        // Given
        DragonRider dragonrider = new DragonRider();
        dragonrider.setEventPublisher(new EventPublisher());
        dragonrider.setEventRepository(new InMemoryEventRepository());
        dragonrider.removeCurrentContext();
        dragonrider.getCurrentContext();
        // When
        dragonrider.stop();
        
        // When
        dragonrider.setEventPublisher(null);
        dragonrider.getEventPublisher();
        dragonrider.stop();
        
        // When
        Event evt = new Event("f1", EventConstants.TARGET_FEATURE, "f2", EventConstants.ACTION_CHECK_OK);
        Assert.assertNotNull(evt.toJson());
        Assert.assertNotNull(evt.toString());
        
        // When
        EventPublisher ep = new EventPublisher();
        new EventPublisher(ep.getRepository(), null);
        ep.setRepository(new InMemoryEventRepository());
        // Then
        Assert.assertNotNull(ep.getRepository());
    }
    
    @Test
    public void enableDisableGroups() {
        // Given
        DragonRider dragonrider = new DragonRider();
        dragonrider.audit();
        dragonrider.setRelicVault(new InMemoryRelicVault());
        dragonrider.createFeature("f1", true);
        dragonrider.createFeature("f2");
        dragonrider.getRelicVault().addToGroup("f1", "g1");
        dragonrider.getRelicVault().addToGroup("f2", "g1");
        
        // When
        dragonrider.disableGroup("g1");
        // Then
        Assert.assertFalse(dragonrider.getFeature("f1").isEnable());
        Assert.assertFalse(dragonrider.getFeature("f2").isEnable());
        
        // When
        dragonrider.enableGroup("g1");
        // Then
        Assert.assertTrue(dragonrider.getFeature("f1").isEnable());
        Assert.assertTrue(dragonrider.getFeature("f2").isEnable());
        
        // When
        dragonrider.enable("f1");
        dragonrider.setFileName(null);
        // Then
        Assert.assertTrue(dragonrider.getFeature("f1").isEnable());
    }
    
    @Test
    public void testReadCoreMetadata() {
        DragonRider dragonrider = new DragonRider();
        dragonrider.getVersion();
        Assert.assertNotNull(dragonrider.getStartTime());
        Assert.assertNotNull(dragonrider.getPropertiesStore());
        Assert.assertNotNull(dragonrider.getCurrentContext());
        Assert.assertNotNull(dragonrider.getProperties());
    }
    
    @Test
    public void testToString() {
        DragonRider dragonrider = new DragonRider("dragonrider.xml");
        dragonrider.toString();
        Assert.assertNotNull(dragonrider.getRelicVault());
        dragonrider.setRelicVault(null);
        dragonrider.setPropertiesStore(null);
        dragonrider.setEventRepository(null);
        dragonrider.setEventPublisher(null);
        dragonrider.setAuthorizationsManager(new DefinedPermissionSecurityManager(Util.set("val1")));
        dragonrider.toString();
        
        dragonrider.removeCurrentContext();
        dragonrider.getCurrentContext();
    }

    @Test
    public void helloWorldTest() {
        // Default : store = inMemory, load features (5) from dragonrider.xml file
        assertEquals(5, dragonrider.getFeatures().size());

        // Dynamically create feature and add it to the store (tests purpose)
        dragonrider.createFeature("sayHello");

        // Enable Feature
        dragonrider.enable("sayHello");

        // Assertion
        assertTrue(dragonrider.exist("sayHello"));
        assertEquals(6, dragonrider.getFeatures().size());
        assertTrue(dragonrider.check("sayHello"));
    }

    @Test
    public void autoCreateFeatureEnableTest() {

        // Default : store = inMemory, load features from dragonrider.xml file
        DragonRider dragonrider = new DragonRider("dragonrider.xml");
        dragonrider.autoCreate();
        assertFalse(dragonrider.exist("autoCreatedFeature"));

        // Auto creation by testing its value
        assertFalse(dragonrider.check("autoCreatedFeature"));

        // Assertion
        assertTrue(dragonrider.exist("autoCreatedFeature"));
    }

    @Test
    public void workingWithFeature() {
        // Initialize with empty store
        DragonRider dragonrider = new DragonRider();

        // Dynamically register new features
        dragonrider.createFeature("f1").enable("f1");

        // Assertions
        assertTrue(dragonrider.exist("f1"));
        assertTrue(dragonrider.check("f1"));
    }
  
    // enabling...

    @Test
    public void testEnableFeature() {
        DragonRider dragonrider = new DragonRider();
        dragonrider.autoCreate(true);
        dragonrider.enable("newffff");
        Assert.assertTrue(dragonrider.exist("newffff"));
        Assert.assertTrue(dragonrider.check("newffff"));
    }

    @Test(expected = FeatureNotFoundException.class)
    public void testEnableFeatureNotExist() {
        dragonrider.enable("newffff");
    }

    // disabling...

    @Test
    public void testDisableFeature() {
        DragonRider dragonrider = new DragonRider();
        dragonrider.autoCreate(true);
        dragonrider.disable("newffff");
        Assert.assertTrue(dragonrider.exist("newffff"));
        Assert.assertFalse(dragonrider.check("newffff"));
    }

    @Test(expected = FeatureNotFoundException.class)
    public void testDisableFeatureNotExist() {
        DragonRider dragonrider = new DragonRider();
        dragonrider.disable("newffff");
    }

    @Test
    public void testGetFeatures() {
        DragonRider dragonrider = new DragonRider("dragonrider.xml");
        Assert.assertEquals(5, dragonrider.getFeatures().size());
    }

    @Test
    public void testFlipped() {
        DragonRider dragonrider = new DragonRider().autoCreate(true).createFeature(
                new Feature("coco", true, "grp2", "", Arrays.asList(new String[] {"ROLEA"})));
        Assert.assertTrue(dragonrider.check("coco"));
        dragonrider.setAuthorizationsManager(mockAuthManager);
        Assert.assertTrue(dragonrider.check("coco"));
        ToggleContext ex = new ToggleContext();
        ex.putString("OK", "OK");
        Assert.assertTrue(dragonrider.check("coco", ex));
        Assert.assertTrue(dragonrider.checkOveridingStrategy("coco", mockFlipStrategy));
        Assert.assertTrue(dragonrider.checkOveridingStrategy("coco", null, null));
        Assert.assertFalse(dragonrider.checkOveridingStrategy("cocorico", mockFlipStrategy));
        // Update Coverage
        dragonrider.setAuthManager("something");
    }
    
    @Test
    public void testOverrideStrategy() {
        DragonRider dragonrider = new DragonRider();
        dragonrider.audit();
        dragonrider.createFeature("N1", true, "description NEWS");
        dragonrider.createFeature("N2", false, "description NEWS");
        Assert.assertTrue(dragonrider.check("N1"));
        Assert.assertFalse(dragonrider.checkOveridingStrategy("N1", new ExpressionFlipStrategy("N1", "N1 & N2")));
    }
        
    @Test
    public void testToString2() {
        Assert.assertTrue(dragonrider.toString().contains(InMemoryRelicVault.class.getCanonicalName()));
    }

    @Test
    public void testExportFeatures() throws IOException {
        Assert.assertNotNull(dragonrider.exportFeatures());
    }

    @Test
    public void authorisationManager() {
        DragonRider dragonrider = new DragonRider();
        dragonrider.setAuthorizationsManager(new DefinedPermissionSecurityManager(null));
        dragonrider.getAuthorizationsManager().toString();
        dragonrider.createFeature("f1");
        dragonrider.check("f1");
        
        dragonrider.setAuthorizationsManager(new DefinedPermissionSecurityManager(new HashSet<String>()));
        dragonrider.getAuthorizationsManager().toString();
        
        dragonrider.setAuthorizationsManager(new DefinedPermissionSecurityManager(Util.set("S1", "S2")));
        dragonrider.getAuthorizationsManager().toString();
    }
    
    @Test
    public void testAllowed() {
        DragonRider dragonrider = new DragonRider();
        dragonrider.setAuthorizationsManager(new DefinedPermissionSecurityManager(Util.set("USER")));
        Feature f1 = new Feature("f1", true, null, null, Util.set("USER"));
        dragonrider.createFeature(f1);
        
        dragonrider.check(f1.getUid());
        dragonrider.isAllowed(f1);
        
    }

    @Test
    public void testImportFeatures() {
        DragonRider dragonrider = new DragonRider();
        List < Feature > listOfFeatures = new ArrayList<Feature>();
        listOfFeatures.add(new Feature("f1", true, null, null, Util.set("USER")));
        dragonrider.importFeatures(listOfFeatures);
        Assert.assertTrue(dragonrider.exist("f1"));
        
        // no Error
        dragonrider.importFeatures(null);
    }
    
    @Test
    public void testImportProperties() {
        DragonRider dragonrider = new DragonRider();
        List < Property<?> > listOfProperties = new ArrayList<Property<?>>();
        listOfProperties.add(new EstateScroll("p1", "v1"));
        dragonrider.importProperties(listOfProperties);
        Assert.assertTrue(dragonrider.getPropertiesStore().existProperty("p1"));
        
        // no Error
        dragonrider.importProperties(null);
    }
    
    @Test
    public void testInitWithEventPublisher() {
        Assert.assertNotNull(new DragonRider().getEventPublisher());
    }
    
    @Test
    public void testEmptyPermission() {
        DragonRider dragonrider = new DragonRider();
        dragonrider.createFeature("f1", true);
        dragonrider.setAuthorizationsManager(new DefinedPermissionSecurityManager("a", new HashSet<String>()));
        Assert.assertTrue(dragonrider.checkOveridingStrategy("f1", new PonderationStrategy(1d)));
        Assert.assertTrue(dragonrider.isAllowed(dragonrider.getFeature("f1")));
    }
    
    @Test
    public void testgetProperty() {
        DragonRider dragonrider = new DragonRider();
        dragonrider.createProperty(new EstateScroll("p1", "v1"));
        Assert.assertNotNull(dragonrider.getProperty("p1"));
        Assert.assertNotNull(dragonrider.getPropertyAsString("p1"));
        Assert.assertEquals("v1", dragonrider.getPropertyAsString("p1"));
    }
    
    @Test
    public void testParseXmlConfigOK() {
        Assert.assertNotNull(new DragonRider().parseXmlConfig("test-featureXmlParserTest-ok.xml"));        
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testParseXmlConfigKO() {
        Assert.assertNotNull(new DragonRider().parseXmlConfig("do-not-ext.xml"));        
    }
    
    @Test
    public void testInitCache() {
        DragonRider dragonrider = new DragonRider();
        dragonrider.cache(new InMemoryCacheManager());
    }

    @Test
    public void testInitAuditProxy() {
        DragonRider dragonrider = new DragonRider();
        dragonrider.setEnableAudit(true);
        dragonrider.getRelicVault();
        dragonrider.setEnableAudit(false);
        dragonrider.getRelicVault();
    }
    
    @Test
    public void getConcreteRelicVault() {
        DragonRider dragonrider = new DragonRider();
        dragonrider.cache(new InMemoryCacheManager());
        Assert.assertNotNull(dragonrider.getCacheProxy());
        Assert.assertNotNull(dragonrider.getConcreteRelicVault());
        Assert.assertNotNull(dragonrider.getConcretePropertyStore());
        dragonrider.setPropertiesStore(new PropertyStoreAuditProxy(dragonrider, dragonrider.getPropertiesStore()));
        Assert.assertNotNull(dragonrider.getConcretePropertyStore());
    }
    
    @Test
    public void testCreateSchema() {
        DragonRider dragonrider = new DragonRider();
        dragonrider.createSchema();
        dragonrider.setRelicVault(null);
        dragonrider.setPropertiesStore(null);
        dragonrider.setEventRepository(null);
        // No error event with null elements
        dragonrider.createSchema();
        Assert.assertNotNull(dragonrider);
    }

}

package org.dragonrider.test.security;

import java.lang.reflect.Constructor;

/*
 * #%L
 * dragonrider-test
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
import org.dragonrider.property.store.InMemoryPropertyStore;
import org.dragonrider.store.InMemoryRelicVault;
import org.dragonrider.test.AssertDragonRider;
import org.dragonrider.test.TestsDragonRiderConstants;
import org.dragonrider.utils.Util;
import org.junit.Before;
import org.junit.Test;

public class AssertTest {
    
    private DragonRider dragonrider = null;
    
    private AssertDragonRider assertDragonRider = null;
    
    @Before
    public void initDRAGONRIDER() {
        if (assertDragonRider == null) {
            dragonrider = new DragonRider();
            dragonrider.setRelicVault(new InMemoryRelicVault("test-dragonrider-features.xml"));
            dragonrider.setPropertiesStore(new InMemoryPropertyStore("test-dragonrider-features.xml"));
            dragonrider.setAuthorizationsManager(new DefaultAuthorisationManager(Util.set("PERM1", "PERM2"), Util.set("PERM1", "PERM2", "PERM3")));
            assertDragonRider = new AssertDragonRider(dragonrider);
        }
    }
    
    @Test
    public void testUserNotAllowed() {
        assertDragonRider.assertThatCurrentUserIsNotAllowedOnFeature("first");
    }
    
    @Test
    public void testExistProperty() {
        assertDragonRider.assertThatPropertyExist("c");
        assertDragonRider.assertThatPropertyDoesNotExist("toto");
        assertDragonRider.assertThatPropertyStoreHasSize(12);
    }
    
    @Test
    public void testUserAllowed() {
        assertDragonRider.assertThatCurrentUserIsAllowedOnFeature("AwesomeFeature");
    }
    
    @Test
    public void testAssertThatFeatureNotFlipped() {
        assertDragonRider.assertThatFeatureNotFlipped("second");
    }
    
    @Test
    public void testAssertThatFeatureDoesNotHaveProperties() {
        assertDragonRider.assertThatFeatureDoesNotHaveProperties("AwesomeFeature");
    }
    
    @Test
    public void testAssertThatFeatureNotInGroup() {
        assertDragonRider.assertThatFeatureNotInGroup("AwesomeFeature", "GRP1");
        assertDragonRider.assertThatFeatureNotInGroup("second", "GRP1");
    }
    
    @Test
    public void eventConstant() throws Exception {
        Constructor<TestsDragonRiderConstants> de = TestsDragonRiderConstants.class.getDeclaredConstructor();
        de.setAccessible(true);
        de.newInstance();
    }
}

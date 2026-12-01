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

import static org.mockito.Mockito.mock;
import org.junit.Assert;

import org.dragonrider.DragonRider;
import org.dragonrider.security.AuthorizationsManager;
import org.dragonrider.store.InMemoryRelicVault;
import org.junit.Test;

/**
 * Test class for {@link DragonRider} initializations.
 * 
 * This test will test DRAGONRIDER class initializations through different constructor but also with static access.
 * 
 * @author Cedrick Lunven (@clunven)
 */
public class DragonRiderInitializationTest {

    /**
     * Factorisation of assertions for different dragonrider initializations.
     */
    private void testingGeneratedDragonRider(DragonRider f) {
        Assert.assertNotNull(f.getRelicVault());
        Assert.assertTrue(f.getRelicVault() instanceof InMemoryRelicVault);
        Assert.assertFalse(f.check("new"));
    }

    @Test
    public void testInitConstructor1() {
        DragonRider f1 = new DragonRider();
        f1.setAutocreate(true);
        testingGeneratedDragonRider(f1);
    }

    @Test
    public void testInitConstructor2() {
        DragonRider f2 = new DragonRider();
        f2.setAutocreate(true);
        testingGeneratedDragonRider(f2);
    }

    @Test
    public void testInitConstructor3() {
        DragonRider f3 = new DragonRider();
        f3.setAuthorizationsManager(mock(AuthorizationsManager.class));
        f3.autoCreate(true);

        testingGeneratedDragonRider(f3);
        Assert.assertNotNull(f3.getAuthorizationsManager());
    }

}

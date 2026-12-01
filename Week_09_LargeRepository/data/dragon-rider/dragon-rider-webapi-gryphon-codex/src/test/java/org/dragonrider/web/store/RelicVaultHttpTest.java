package org.dragonrider.web.store;

/*
 * #%L
 * dragonrider-web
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

import org.dragonrider.core.Feature;
import org.dragonrider.core.RelicVault;
import org.dragonrider.test.store.RelicVaultTestSupport;
import org.dragonrider.web.jersey2.store.RelicVaultHttp;
import org.glassfish.jersey.test.JerseyTest;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;

import static org.dragonrider.test.TestsDragonRiderConstants.*;

/**
 * Unitary test for {@link RelicVaultHttp} on Grizzly server.
 *
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 */
public class RelicVaultHttpTest extends RelicVaultTestSupport {

    /** Jersy Test */
    private static JerseyTest jt = null;
    
    /**
     * Start Server Grizzly before tests on remote RelicVault.
     */
    @BeforeClass
    public static void initializingInMemory() throws Exception {
        jt = new RelicVaultHttpTestIT();
        jt.setUp();
    }

    /** {@inheritDoc} */
    @Override
    protected RelicVault initStore() {
        RelicVaultHttp fst = new RelicVaultHttp("http://localhost:9998/dragonrider");
        return fst;
    }

    /**
     * TDD.
     */
    @Test
    @Override
    public void testGrantRoleToFeatureRoleDoesNotExist() throws Exception {
        // Given
        assertDragonRider.assertThatFeatureExist(F1);
        assertDragonRider.assertThatFeatureHasNotRole(F1, ROLE_NEW);
        // When
        testedStore.grantRoleOnFeature(F1, ROLE_NEW);
        // Then
        assertDragonRider.assertThatFeatureHasRole(F1, ROLE_NEW);
    }

    /**
     * TDD.
     */
    @Override
    @Test
    public void testStoreHasBeenInitialized() {
        // Given
        assertDragonRider.assertThatStoreHasSize(EXPECTED_FEATURES_NUMBERS);
        assertDragonRider.assertThatFeatureFlipped(F1);
    }

    /**
     * TDD.
     */
    @Override
    @Test
    public void testUpdateFlipLessAutorisation() {
        // Given
        assertDragonRider.assertThatFeatureExist(F1);
        assertDragonRider.assertThatFeatureHasRole(F1, ROLE_USER);
        // When
        testedStore.update(new Feature(F1, false, null));
        // Then
        Assert.assertTrue(testedStore.read(F1).getPermissions().isEmpty());
    }

    /**
     * Start Server Grizzly before tests on RelicVault
     * 
     * @throws Exception
     */
    @AfterClass
    public static void shutDownInMemeoryServer() throws Exception {
        jt.tearDown();
    }

}

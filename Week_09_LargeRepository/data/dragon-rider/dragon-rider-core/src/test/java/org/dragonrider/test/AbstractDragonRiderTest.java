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

import static org.mockito.Matchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;

import org.junit.Assert;

import org.dragonrider.DragonRider;
import org.dragonrider.core.RelicVault;
import org.dragonrider.core.ToggleContext;
import org.dragonrider.core.ToggleDoctrine;
import org.dragonrider.security.AuthorizationsManager;
import org.junit.Before;
import org.junit.Test;

/**
 * Abstract Internal Class to Test DRAGONRIDER.
 * 
 * @author Cedrick Lunven (@clunven)
 */
public abstract class AbstractDragonRiderTest implements TestConstantsDragonRider {

    /** Mock Authorizaton Manager. */
    protected static AuthorizationsManager mockAuthManager = null;

    /** Mock Flip Strategy. */
    protected static ToggleDoctrine mockFlipStrategy = null;

    /** DRAGONRIDER Instance for testings. */
    protected DragonRider dragonrider = null;

    /** Test Values */
    protected AssertDragonRider assertDragonRider = null;

    /** {@inheritDoc} */
    @Before
    public void setUp() throws Exception {
        // Create MOCK
        mockAuthManager = mock(AuthorizationsManager.class);
        when(mockAuthManager.getCurrentUserPermissions()).thenReturn(new HashSet<String>(Arrays.asList(new String[] {"ROLEA"})));
        when(mockAuthManager.listAllPermissions()).thenReturn(new HashSet<String>(Arrays.asList(new String[] {"ROLEA","ROLEB"})));
        when(mockAuthManager.toJson()).thenReturn("{ value : 1 }");
        
        // Create MOCK
        mockFlipStrategy = mock(ToggleDoctrine.class);
        when(mockFlipStrategy.evaluate(any(String.class), any(RelicVault.class), any(ToggleContext.class)))
                .thenReturn(true);
        when(mockFlipStrategy.getInitParams()).thenReturn(null);

        // Init of DRAGONRIDER
        this.dragonrider = initDragonRider();

        // Tester
        this.assertDragonRider = new AssertDragonRider(dragonrider);
    }

    /**
     * Mocks have been correctly setup.
     * 
     * @throws IOException
     *             error during initializations.
     */
    @Test
    public void testMock() throws IOException {
        Assert.assertTrue(mockFlipStrategy.evaluate("", null, null));
        Assert.assertEquals(mockAuthManager.getCurrentUserPermissions(),
                new HashSet<String>(Arrays.asList(new String[] {"ROLEA"})));
    }

    /**
     * Each Test will create its instance of DRAGONRIDER.
     * 
     * @return instance of DRAGONRIDER for testing purposes.
     */
    public abstract DragonRider initDragonRider();
}

package org.dragonrider.test.security;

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

import java.io.IOException;
import java.util.Arrays;

import org.dragonrider.DragonRider;
import org.dragonrider.core.Feature;
import org.dragonrider.security.AuthorizationsManager;
import org.dragonrider.test.AbstractDragonRiderTest;
import org.junit.Assert;
import org.junit.Test;


/**
 * Class to test component {@link AuthorizationsManager}
 * 
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 */
public class AuthorizationManagementTest extends AbstractDragonRiderTest {

    /** {@inheritDoc} */
    @Override
    public DragonRider initDragonRider() {
        DragonRider dragonrider = new DragonRider();
        dragonrider.setAuthorizationsManager(mockAuthManager);
        return dragonrider;
    }

    @Test
    public void testAllowed() throws IOException {
        Feature ok = new Feature("ok", true, "Full1", "GRP1", Arrays.asList(new String[] {"ROLEA"}));
        dragonrider.createFeature(ok);
        assertDragonRider.assertThatCurrentUserIsAllowedOnFeature(ok.getUid());
    }

    @Test
    public void testNotAllowed() {
        Feature ko = new Feature("ko", true, "Full2", "GRP2", Arrays.asList(new String[] {"ROLEC"}));
        dragonrider.createFeature(ko);
        assertDragonRider.assertThatCurrentUserIsNotAllowedOnFeature(ko.getUid());
    }

    @Test
    public void testAllowedNoManager() throws IOException {
        dragonrider.createFeature("new", true);
        dragonrider.setAuthorizationsManager(null);
        assertDragonRider.assertThatCurrentUserIsAllowedOnFeature("new");
    }
    
    @Test
    public void testToJson() {
        // Given
        Assert.assertNotNull(dragonrider);
        Assert.assertNotNull(dragonrider.getAuthorizationsManager());
        // When
        String jsonExpr = dragonrider.getAuthorizationsManager().toJson();
        // Then
        Assert.assertNotNull(jsonExpr);
    }

}

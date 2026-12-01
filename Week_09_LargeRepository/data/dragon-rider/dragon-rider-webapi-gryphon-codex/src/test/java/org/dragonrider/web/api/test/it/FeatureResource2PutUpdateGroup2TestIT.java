package org.dragonrider.web.api.test.it;

import javax.ws.rs.client.Entity;
import javax.ws.rs.client.WebTarget;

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

import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.Response.Status;

import org.dragonrider.core.Feature;
import org.dragonrider.web.api.resources.domain.FeatureApiBean;
import org.junit.Assert;
import org.junit.Test;

import static org.dragonrider.test.TestsDragonRiderConstants.*;

/**
 * Externalisation of PUT REQUEST.
 *
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 */
public class FeatureResource2PutUpdateGroup2TestIT extends AbstractWebResourceTestIT {

    /**
     * TDD, update by adding in the authorization
     */
    @Test
    public void testPut_upsertUpdateAddGroup() {
        // Given
        assertDRAGONRIDER.assertThatFeatureExist(F3);
        assertDRAGONRIDER.assertThatFeatureIsInGroup(F3, G1);
        // When
        Feature f3 = dragonrider.getFeature(F3);
        f3.setGroup("");
        
        
        WebTarget webResFeat = resourceFeatures().path(F3);
        Response res = webResFeat//
                .request(MediaType.APPLICATION_JSON)//
                .put(Entity.entity(new FeatureApiBean(f3), MediaType.APPLICATION_JSON), Response.class);
   
        // Then HTTPResponse
        Assert.assertEquals(Status.NO_CONTENT.getStatusCode(), res.getStatus());
        // Then Object Entity : null
        // Then
        assertDRAGONRIDER.assertThatFeatureNotInGroup(F3, G1);
    }


}

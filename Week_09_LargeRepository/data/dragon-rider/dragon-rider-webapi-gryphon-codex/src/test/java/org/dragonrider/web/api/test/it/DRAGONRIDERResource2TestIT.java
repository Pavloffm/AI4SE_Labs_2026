package org.dragonrider.web.api.test.it;

import javax.ws.rs.client.Entity;
import javax.ws.rs.core.Form;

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
import org.dragonrider.store.InMemoryRelicVault;
import org.dragonrider.strategy.ClientFilterStrategy;
import org.junit.Assert;
import org.junit.Test;

import static org.dragonrider.test.TestsDragonRiderConstants.*;
import static org.dragonrider.web.DragonRiderWebConstants.*;

/**
 * Test core web resources /dragonrider
 *
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 */
public class DRAGONRIDERResource2TestIT extends AbstractWebResourceTestIT {

    /**
     * TDD.
     */
    @Test
    public void testGet() {
        // Given
        Assert.assertEquals(InMemoryRelicVault.class, dragonrider.getRelicVault().getClass());
        // When
        Response resHttp = resourcedragonridergonrider().request(MediaType.APPLICATION_JSON).get(Response.class);
        
        // Then, HTTPResponse
        Assert.assertEquals("Expected status is 200", Status.OK.getStatusCode(), resHttp.getStatus());
        
        // Then, Entity Object
        Assert.assertTrue(resHttp.readEntity(String.class).contains("uptime"));
    }

    /**
     * TDD.
     */
    @Test
    public void testPostIsNotFlipped() {
        // Given
        assertDRAGONRIDER.assertThatFeatureExist(F4);
        dragonrider.disable(F4);
        assertDRAGONRIDER.assertThatFeatureNotFlipped(F4);
        
        // When
        Response resHttp = resourcedragonridergonrider().path(OPERATION_CHECK).path(F4)//
                // content-type
                .request(MediaType.APPLICATION_FORM_URLENCODED_TYPE)
                // Accept : Text Plain
                .accept(MediaType.TEXT_PLAIN_TYPE)
                // Method and post URL ENCODED
                .post(Entity.form(new Form()));
        
        // Then
        String resEntity = resHttp.readEntity(String.class);
        Assert.assertEquals("Expected status is 200", Status.OK.getStatusCode(), resHttp.getStatus());
        Assert.assertNotNull(resEntity);
        Assert.assertFalse(Boolean.valueOf(resEntity));
    }
    
    /**
     * TDD.
     */
    @Test
    public void testPostIsNotFlippedGET() {
        // Given
        assertDRAGONRIDER.assertThatFeatureExist(F4);
        dragonrider.disable(F4);
        assertDRAGONRIDER.assertThatFeatureNotFlipped(F4);
        
        // When
        Response resHttp = resourcedragonridergonrider() //
                .path(OPERATION_CHECK).path(F4) //
                .request().get(Response.class);
        
        // Then
        String resEntity = resHttp.readEntity(String.class);
        Assert.assertEquals("Expected status is 200", Status.OK.getStatusCode(), resHttp.getStatus());
        Assert.assertNotNull(resEntity);
        Assert.assertFalse(Boolean.valueOf(resEntity));
    }

    /**
     * TDD.
     */
    @Test
    public void testPostIsFlipped() {
        // Given
        assertDRAGONRIDER.assertThatFeatureExist(F2);
        dragonrider.getRelicVault().enable(F2);
        assertDRAGONRIDER.assertThatFeatureExist(F4);
        dragonrider.getRelicVault().enable(F4);
        assertDRAGONRIDER.assertThatFeatureFlipped(F4);
        // When
        Form formData = new Form();
        formData.param(POST_PARAMNAME_FEATURE_UID, F4);
        Response resHttp = resourcedragonridergonrider().path(OPERATION_CHECK).path(F4)
                // content-type
                .request(MediaType.APPLICATION_FORM_URLENCODED_TYPE)
                // Accept : Text Plain
                .accept(MediaType.TEXT_PLAIN_TYPE)
                // Method and post URL ENCODED
                .post(Entity.form(new Form()));
        
        // Then
        String resEntity = resHttp.readEntity(String.class);
        Assert.assertEquals("Expected status is 200", Status.OK.getStatusCode(), resHttp.getStatus());
        Assert.assertNotNull(resEntity);
        Assert.assertTrue(Boolean.valueOf(resEntity));
    }

    /**
     * TDD.
     */
    @Test
    public void testPostIsFlippedNotFound() {
        // Given
        assertDRAGONRIDER.assertThatFeatureDoesNotExist(F_DOESNOTEXIST);
        // When
        Response resHttp = resourcedragonridergonrider().path(OPERATION_CHECK).path(F_DOESNOTEXIST).request().get(Response.class);
        String resEntity = resHttp.readEntity(String.class);
        // Then
        Assert.assertEquals("Expected status is 404", Status.NOT_FOUND.getStatusCode(), resHttp.getStatus());
        Assert.assertNotNull(resEntity);
        Assert.assertTrue("Invalid error message : " + resEntity, resEntity.contains("not exist"));
    }

    /**
     * TDD.
     */
    @Test
    public void testPostIsFlippedInvalidParameter() {
        // Given
        Feature featureWithParameters = new Feature("FWIP", true);
        featureWithParameters.setToggleDoctrine(new ClientFilterStrategy("C1,C2"));
        dragonrider.createFeature(featureWithParameters);
        assertDRAGONRIDER.assertThatFeatureExist("FWIP");
        // When
        Form formData = new Form();
        formData.param("InvalidParameter", "localhost");
        Response resHttp = resourcedragonridergonrider().path(OPERATION_CHECK) //
                .path("FWIP") //
                // content-type
                .request(MediaType.APPLICATION_FORM_URLENCODED_TYPE)
                // Accept : Text Plain
                .accept(MediaType.TEXT_PLAIN_TYPE)
                // Method and post URL ENCODED
                .post(Entity.form(new Form()));
        String resEntity = resHttp.readEntity(String.class);

        // Then
        Assert.assertEquals("Expected status is 400", Status.BAD_REQUEST.getStatusCode(), resHttp.getStatus());
        Assert.assertNotNull(resEntity);
        Assert.assertTrue(resEntity.contains("Invalid parameter"));
        dragonrider.delete("FWIP");
    }

    /**
     * TDD.
     */
    @Test
    public void testPostIsFlippedWithParameters() {
        // Given
        // Given
        Feature featureWithParameters = new Feature("FWP", true);
        featureWithParameters.setToggleDoctrine(new ClientFilterStrategy("C1,C2"));
        dragonrider.createFeature(featureWithParameters);
        assertDRAGONRIDER.assertThatFeatureExist("FWP");
        
        // When
        Form formData = new Form();
        formData.param("clientHostName", "localhost");
        Response resHttp = resourcedragonridergonrider().path(OPERATION_CHECK) //
                .path("FWP") //
                // content-type
                .request(MediaType.APPLICATION_FORM_URLENCODED_TYPE)
                // Accept : Text Plain
                .accept(MediaType.TEXT_PLAIN_TYPE)
                // Method and post URL ENCODED
                .post(Entity.form(formData));
        String resEntity = resHttp.readEntity(String.class);
        
        // Then
        Assert.assertEquals("Expected status is 200", Status.OK.getStatusCode(), resHttp.getStatus());
        Assert.assertNotNull(resEntity);
        Assert.assertFalse(Boolean.valueOf(resEntity));
        dragonrider.delete("FWP");
    } 

}

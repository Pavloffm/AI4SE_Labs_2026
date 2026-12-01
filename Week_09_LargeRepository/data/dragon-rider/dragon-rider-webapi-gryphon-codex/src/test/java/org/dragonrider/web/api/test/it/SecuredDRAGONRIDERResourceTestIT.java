package org.dragonrider.web.api.test.it;

import static org.dragonrider.test.TestsDragonRiderConstants.F4;
import static org.dragonrider.test.TestsDragonRiderConstants.TEST_FEATURES_FILE;
import static org.dragonrider.web.DragonRiderWebConstants.HEADER_AUTHORIZATION;
import static org.dragonrider.web.DragonRiderWebConstants.OPERATION_DISABLE;
import static org.dragonrider.web.DragonRiderWebConstants.PARAM_AUTHKEY;
import static org.dragonrider.web.DragonRiderWebConstants.RESOURCE_FEATURES;
import static org.dragonrider.web.DragonRiderWebConstants.RESOURCE_GROUPS;
import static org.dragonrider.web.DragonRiderWebConstants.RESOURCE_STORE;

/*
 * #%L
 * dragonrider-web
 * %%
 * Copyright (C) 2013 - 2015 DragonRider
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

import javax.ws.rs.Path;
import javax.ws.rs.client.Entity;
import javax.ws.rs.client.WebTarget;
import javax.ws.rs.core.Application;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.Response.Status;

import org.dragonrider.DragonRider;
import org.dragonrider.store.InMemoryRelicVault;
import org.dragonrider.test.AssertDragonRider;
import org.dragonrider.web.api.DragonRiderJacksonMapper;
import org.dragonrider.web.api.resources.DragonRiderResource;
import org.dragonrider.web.api.security.DRAGONRIDERSecurityContextAuthenticationManager;
import org.dragonrider.web.api.utils.ClientHttpUtils;
import org.dragonrider.web.jersey2.store.RelicVaultHttp;
import org.glassfish.jersey.test.grizzly.GrizzlyTestContainerFactory;
import org.glassfish.jersey.test.spi.TestContainerFactory;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;

import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Force security through API KEY and check.
 *
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 */
public class SecuredDRAGONRIDERResourceTestIT  extends AbstractWebResourceTestIT {
    
    /** Relative resource. */
    public final static String APIPATH = DragonRiderResource.class.getAnnotation(Path.class).value();

    /** Assert for this dragonrider instance. */
    protected static AssertDragonRider assertDRAGONRIDER;

    /** Current dragonrider. */
    protected static DragonRider dragonrider = new DragonRider(TEST_FEATURES_FILE);
    
    /** Jackson serializer. */
    protected ObjectMapper jacksonMapper;
    
    /** {@inheritDoc} */
    @Override
    @Before
    public void setUp() throws Exception {
        super.setUp();
        // Bridge security between dragonrider and jersey
        dragonrider.setAuthorizationsManager(new DRAGONRIDERSecurityContextAuthenticationManager());
        if (assertDRAGONRIDER == null) {
            assertDRAGONRIDER = new AssertDragonRider(dragonrider);
        }
    }
    
    @Override
    protected Application configure() {
        return new SecuredJersey2Application(dragonrider);
    }
    
    
    /**
     * Serialize with custom jackson.
     * @param o
     *      current object
     * @return
     *      serialize
     */
    protected String toJson(Object o) {
        try {
            if (jacksonMapper == null) {
                jacksonMapper = new DragonRiderJacksonMapper().getContext(getClass());
            }
            return jacksonMapper.writeValueAsString(o);
        } catch (Exception e) {
            throw new IllegalArgumentException("Cannot serialize", e);
        }
    }
    

    /** {@inheritDoc} */
    @Override
    public TestContainerFactory getTestContainerFactory() {
        return new GrizzlyTestContainerFactory();
    }
    
    /**
     * Convenient method to get a resource for {@link DragonRiderResource}
     * 
     * @return web resource
     */
    protected WebTarget resourcedragonridergonrider() {
        return target().path(APIPATH);
    }

    /**
     * Convenient method to get a resource for {@link RelicVaultHttp}
     * 
     * @return web resource
     */
    protected WebTarget resourceStore() {
        return resourcedragonridergonrider().path(RESOURCE_STORE);
    }

    /**
     * Convenient method to get a resource for {@link FeaturesResource}
     * 
     * @return web resource
     */
    protected WebTarget resourceFeatures() {
        return resourceStore().path(RESOURCE_FEATURES);
    }

    /**
     * Convenient method to get a resource for {@link GroupsResource}
     * 
     * @return web resource
     */
    protected WebTarget resourceGroups() {
        return resourceStore().path(RESOURCE_GROUPS);
    }
    
    /**
     * TDD.
     */
    @Test
    public void testKONotAuthorizedNoApiKeyNorCredentials() {
        // Given
        Assert.assertEquals(InMemoryRelicVault.class, dragonrider.getRelicVault().getClass());
        // When
        Response resHttp = resourcedragonridergonrider().request(MediaType.APPLICATION_JSON).get();
        // Then, HTTPResponse
        Assert.assertEquals("Expected status is 401", Status.UNAUTHORIZED.getStatusCode(), resHttp.getStatus());
    }
    
    /**
     * TDD.
     */
    @Test
    public void testOKWithApiKey() {
        // Given
        Assert.assertEquals(InMemoryRelicVault.class, dragonrider.getRelicVault().getClass());
        // When
        Response resHttp = resourcedragonridergonrider() //
                .request(MediaType.APPLICATION_JSON)
                .header(HEADER_AUTHORIZATION, PARAM_AUTHKEY + "=456" ).get();
        // Then, HTTPResponse
        Assert.assertEquals("Expected status is 200", Status.OK.getStatusCode(), resHttp.getStatus());
    }
    
    /**
     * TDD.
     */
    @Test
    public void testKOWithInvalidApiKey() {
        // Given
        Assert.assertEquals(InMemoryRelicVault.class, dragonrider.getRelicVault().getClass());
        // When
        Response resHttp = resourcedragonridergonrider() //
                .request(MediaType.APPLICATION_JSON)
                .header(HEADER_AUTHORIZATION, PARAM_AUTHKEY + "=INVALID" ).get();
        // Then, HTTPResponse
        Assert.assertEquals("Expected status is 401", Status.UNAUTHORIZED.getStatusCode(), resHttp.getStatus());
    }
    
    /**
     * TDD.
     */
    @Test
    public void testOKWithCredentials() {
        // Given
        Assert.assertEquals(InMemoryRelicVault.class, dragonrider.getRelicVault().getClass());
        // When
        String authent = ClientHttpUtils.buildAuthorization4UserName("user", "user");
        Response resHttp = resourcedragonridergonrider() //
                .request(MediaType.APPLICATION_JSON)
                .header(HEADER_AUTHORIZATION, authent).get();
        // Then, HTTPResponse
        Assert.assertEquals("Expected status is 200", Status.OK.getStatusCode(), resHttp.getStatus());
    }
    
    /**
     * TDD.
     */
    @Test
    public void testKOWithInvalidUserName() {
        // Given
        Assert.assertEquals(InMemoryRelicVault.class, dragonrider.getRelicVault().getClass());
        // When
        String authent = ClientHttpUtils.buildAuthorization4UserName("invalidUser", "user");
        Response resHttp = resourcedragonridergonrider() //
                .request(MediaType.APPLICATION_JSON)
                .header(HEADER_AUTHORIZATION, authent).get();
        
        // Then, HTTPResponse
        Assert.assertEquals("Expected status is 401", Status.UNAUTHORIZED.getStatusCode(), resHttp.getStatus());
    }
    
    /**
     * TDD.
     */
    @Test
    public void testKOWithInvalidPassword() {
        // Given
        Assert.assertEquals(InMemoryRelicVault.class, dragonrider.getRelicVault().getClass());
        // When
        String authent = ClientHttpUtils.buildAuthorization4UserName("user", "invalidPassword");
        Response resHttp = resourcedragonridergonrider() //
                .request(MediaType.APPLICATION_JSON)
                .header(HEADER_AUTHORIZATION, authent).get();
        // Then, HTTPResponse
        Assert.assertEquals("Expected status is 401", Status.UNAUTHORIZED.getStatusCode(), resHttp.getStatus());
    }
    
    /**
     * TDD.
     * 
     * Authorization filter is not used it all unit testing launch at once :(
     */
    @Test
    @Ignore
    public void testKOWithReadOnlyApiKey() {
        // Given
        assertDRAGONRIDER.assertThatFeatureExist(F4);
        assertDRAGONRIDER.assertThatFeatureIsEnabled(F4);
        // When
        Response resHttp = resourceFeatures().path(F4).path(OPERATION_DISABLE)
                .request(MediaType.APPLICATION_JSON)
                .header(HEADER_AUTHORIZATION, PARAM_AUTHKEY + "=123" ).post(Entity.text(""));
        
         Assert.assertEquals("Expected status is FORBIDDEN", Status.FORBIDDEN.getStatusCode(), resHttp.getStatus());
    }
    
    /**
     * TDD.
     *
    @Test
    public void testBridgeSecurityContext_PermissionDenied() {
        // Given
        assertDRAGONRIDER.assertThatFeatureExist(F1);
        assertDRAGONRIDER.assertThatFeatureIsEnabled(F1);
        // When
        ClientResponse resHttp = resourcedragonridergonrider().path(OPERATION_CHECK).path(F1).//
                type(MediaType.APPLICATION_JSON).//
                header(HEADER_AUTHORIZATION, RelicVaultHttp.buildAuthorization4UserName("user", "user")). //
                get(ClientResponse.class);
        
        String resEntity = resHttp.getEntity(String.class);
        // Then
        Assert.assertEquals("Expected status is 200", Status.OK.getStatusCode(), resHttp.getStatus());
        Assert.assertNotNull(resEntity);
        Assert.assertFalse(Boolean.valueOf(resEntity));
    }
    
    /**
     * TDD.
     *
    @Test
    public void testBridgeSecurityContext_PermissionGranted() {
        // Given
        assertDRAGONRIDER.assertThatFeatureExist(F1);
        assertDRAGONRIDER.assertThatFeatureIsEnabled(F1);
        // When
        ClientResponse resHttp = 
                resourcedragonridergonrider().path(OPERATION_CHECK).path(F1).//
                type(MediaType.APPLICATION_JSON).//
                header(HEADER_AUTHORIZATION, RelicVaultHttp.buildAuthorization4UserName("admin", "admin")). //
                get(ClientResponse.class);
        
        String resEntity = resHttp.getEntity(String.class);
        // Then
        Assert.assertEquals("Expected status is 200", Status.OK.getStatusCode(), resHttp.getStatus());
        Assert.assertNotNull(resEntity);
        Assert.assertTrue(Boolean.valueOf(resEntity));
    }*/


}

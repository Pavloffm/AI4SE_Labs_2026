package org.dragonrider.web.api.test.filter;

/*
 * #%L
 * dragonrider-webapi-gryphoncodex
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


import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.lang.reflect.Method;

import javax.ws.rs.WebApplicationException;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ResourceInfo;
import javax.ws.rs.core.UriInfo;

import org.dragonrider.utils.Util;
import org.dragonrider.web.ApiConfig;
import org.dragonrider.web.api.security.DragonRiderAuthorizationFilter;
import org.dragonrider.web.api.security.DragonRiderSecurityContext;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class SecurityAuthorizationFilterTest {
    
    private Class<?> targetResource = MockResourceClass.class;
    
    private Method methodDeny;
    
    private Method methodPermit;
    
    private Method methodRole;

    private Method methodNothing;

    @Before
    public void initResources() throws Exception {
        targetResource  = MockResourceClass.class;
        methodDeny      = targetResource.getMethod("denyAll", new Class[]{});
        methodPermit    = targetResource.getMethod("permitAll", new Class[]{});
        methodRole      = targetResource.getMethod("user", new Class[]{});
        methodNothing   = targetResource.getMethod("nothing", new Class[]{});
    }
    
    @Test(expected = WebApplicationException.class)
    public void testDenyAll() throws IOException {
        // Given
        DragonRiderAuthorizationFilter faf = new DragonRiderAuthorizationFilter();
        ContainerRequestContext mockRequest = mock(ContainerRequestContext.class);
        UriInfo                 mockUriInfo = mock(UriInfo.class);
        ResourceInfo mockResInfo = mock(ResourceInfo.class);
        when(mockResInfo.getResourceMethod()).thenReturn(methodDeny);
        faf.setInfo(mockResInfo);
        when(mockUriInfo.getPath()).thenReturn("localhost");
        when(mockRequest.getSecurityContext()).thenReturn(new DragonRiderSecurityContext("user", "", Util.set("USER")));
        when(mockRequest.getUriInfo()).thenReturn(mockUriInfo);
        // When
        faf.filter(mockRequest);
        // Then expecte 403
    }
    
    @Test
    public void testPermitAll() throws IOException {
        // Given
        DragonRiderAuthorizationFilter faf = new DragonRiderAuthorizationFilter();
        ContainerRequestContext mockRequest = mock(ContainerRequestContext.class);
        UriInfo                 mockUriInfo = mock(UriInfo.class);
        ResourceInfo mockResInfo = mock(ResourceInfo.class);
        when(mockResInfo.getResourceMethod()).thenReturn(methodPermit);
        faf.setInfo(mockResInfo);
        when(mockUriInfo.getPath()).thenReturn("localhost");
        when(mockRequest.getSecurityContext()).thenReturn(new DragonRiderSecurityContext("user", "", Util.set("USER")));
        when(mockRequest.getUriInfo()).thenReturn(mockUriInfo);
        // When
        faf.filter(mockRequest);
        // Then expecte 403
    }
    
    @Test
    public void testRoleAllowed() throws IOException {
        // Given
        DragonRiderAuthorizationFilter faf = new DragonRiderAuthorizationFilter();
        ContainerRequestContext mockRequest = mock(ContainerRequestContext.class);
        UriInfo                 mockUriInfo = mock(UriInfo.class);
        ResourceInfo mockResInfo = new ResourceInfo() {
            public Method getResourceMethod()  { return methodRole;     }
            public Class<?> getResourceClass() { return targetResource; }
        };
        faf.setInfo(mockResInfo);
        when(mockUriInfo.getPath()).thenReturn("localhost");
        when(mockRequest.getSecurityContext()).thenReturn(new DragonRiderSecurityContext("user", "", Util.set("USER")));
        when(mockRequest.getUriInfo()).thenReturn(mockUriInfo);
        // When
        faf.filter(mockRequest);
        // Then expecte 403
    }
    
    
    @Test
    public void testRoleNothing() throws IOException {
        // Given
        DragonRiderAuthorizationFilter faf = new DragonRiderAuthorizationFilter();
        ContainerRequestContext mockRequest = mock(ContainerRequestContext.class);
        UriInfo                 mockUriInfo = mock(UriInfo.class);
        ResourceInfo mockResInfo = new ResourceInfo() {
            public Method getResourceMethod()  { return methodNothing;     }
            public Class<?> getResourceClass() { return targetResource; }
        };
        faf.setInfo(mockResInfo);
        when(mockUriInfo.getPath()).thenReturn("localhost");
        when(mockRequest.getSecurityContext()).thenReturn(new DragonRiderSecurityContext("user", "", Util.set("USER")));
        when(mockRequest.getUriInfo()).thenReturn(mockUriInfo);
        // When
        faf.filter(mockRequest);
        // OK
    }
    

    @Test(expected = WebApplicationException.class)
    public void testRoleAllowedInvalid() throws IOException {
        // Given
        DragonRiderAuthorizationFilter faf = new DragonRiderAuthorizationFilter();
        ContainerRequestContext mockRequest = mock(ContainerRequestContext.class);
        UriInfo                 mockUriInfo = mock(UriInfo.class);
        ResourceInfo mockResInfo = new ResourceInfo() {
            public Method getResourceMethod()  { return methodRole;     }
            public Class<?> getResourceClass() { return targetResource; }
        };
        faf.setInfo(mockResInfo);
        when(mockUriInfo.getPath()).thenReturn("localhost");
        when(mockRequest.getSecurityContext()).thenReturn(new DragonRiderSecurityContext("user", "", Util.set("OTHER")));
        when(mockRequest.getUriInfo()).thenReturn(mockUriInfo);
        // When
        faf.filter(mockRequest);
        // Then expecte 403
    }
    
    @Test
    public void testAccessors() throws IOException {
        // Given
        DragonRiderAuthorizationFilter faf = new DragonRiderAuthorizationFilter();
        Assert.assertNull(faf.getInfo());
        Assert.assertNull(DragonRiderAuthorizationFilter.getApiConfig());
        DragonRiderAuthorizationFilter.setApiConfig(new ApiConfig());
        Assert.assertNotNull(DragonRiderAuthorizationFilter.getApiConfig());
    }
}

package org.dragonrider.web.api.resources;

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

import javax.annotation.security.RolesAllowed;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.HttpHeaders;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.MultivaluedMap;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.Response.Status;

import org.dragonrider.core.ToggleContext;
import org.dragonrider.exception.FeatureNotFoundException;
import org.dragonrider.security.AuthorizationsManager;
import org.dragonrider.web.DragonRiderWebConstants;
import org.dragonrider.web.api.resources.domain.AuthorizationsManagerApiBean;
import org.dragonrider.web.api.resources.domain.DragonRiderStatusApiBean;
import org.dragonrider.web.api.security.DRAGONRIDERSecurityContextHolder;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

import static org.dragonrider.web.DragonRiderWebConstants.*;

/**
 * This is the parent class for DRAGONRIDER the REST API.
 * 
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 */
@Path("/dragonrider")
@Produces(MediaType.APPLICATION_JSON)
@RolesAllowed({DragonRiderWebConstants.ROLE_READ})
@Api(value = "/dragonrider")
public class DragonRiderResource extends AbstractResource {
    
    /**
     * Provide core information on dragonrider and available sub resources.
     * @return
     *      status bean
     */
    @GET
    @ApiOperation(
            value= "Display <b>dragonrider</b> status overview",
            notes= "Display informations related to <b>Monitoring</b>, <b>Security</b>, <b>Cache</b> and <b>Store</b>")
    @ApiResponses(
                @ApiResponse(code = 200, message= "Success, return status of dragonrider instance", response=DragonRiderStatusApiBean.class))
    @Produces(MediaType.APPLICATION_JSON)
    public DragonRiderStatusApiBean getStatus() {
       return new DragonRiderStatusApiBean(dragonrider);
    }
    
    /**
     * Display security resources.
     * 
     * @return
     *      api bean, representation of authorization manager
     */
    @GET
    @Path("/" + RESOURCE_SECURITY)
    @Produces(MediaType.APPLICATION_JSON)
    @ApiOperation(value= "Display <b>Security</b> informations (permissions manager)", 
    notes="Security is implemented through dedicated <b>AuthorizationsManager</b> but it's not mandatory")
    @ApiResponses({ @ApiResponse(code = 200, message= "Status of current dragonrider security bean", response=AuthorizationsManagerApiBean.class),
                    @ApiResponse(code = 404, message= "No security defined, no response") })
    public Response getSecurityStatus() {
        AuthorizationsManager authMgner = dragonrider.getAuthorizationsManager();
        if (null == authMgner) {
            return Response.status(Status.NOT_FOUND).entity("No security has been defined").build();
        }
        return Response.ok(new AuthorizationsManagerApiBean(authMgner)).build();
    }
    
    /**
     * Check if feature if flipped
     * 
     * @param formParams
     *      target custom params
     * @return
     *      boolean if feature if flipped
     */
    @GET
    @Path("/" + OPERATION_CHECK + "/{uid}") 
    @Produces(MediaType.TEXT_PLAIN)
    @ApiOperation(value= "<b>Simple check</b> feature toggle", response=Boolean.class)
    @ApiResponses({
        @ApiResponse(code = 200, message= "if feature is flipped"),
        @ApiResponse(code = 400, message= "Invalid parameter"),
        @ApiResponse(code = 404, message= "feature has not been found")})
    public Response check(@Context HttpHeaders headers, @PathParam("uid") String uid) {
        // HoldSecurity Context
        DRAGONRIDERSecurityContextHolder.save(securityContext);
        
        // Expected Custom FlipStrategy (JSON)
        if (!dragonrider.getRelicVault().exist(uid)) {
            String errMsg = new FeatureNotFoundException(uid).getMessage();
            return Response.status(Response.Status.NOT_FOUND).entity(errMsg).build();
        }
        return Response.ok(String.valueOf(dragonrider.check(uid))).build();
    }
    
    /**
     * Check if feature if flipped
     * 
     * @param formParams
     *      target custom params
     * @return
     *      boolean if feature if flipped
     */
    @POST
    @Path("/" + OPERATION_CHECK + "/{uid}") 
    @Produces(MediaType.TEXT_PLAIN)
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @ApiOperation(value= "<b>Advanced check</b> feature toggle (parameterized)", response=Boolean.class)
    @ApiResponses({
        @ApiResponse(code = 200, message= "if feature is flipped"),
        @ApiResponse(code = 400, message= "Invalid parameter")})
    public Response checkPOST(@Context HttpHeaders headers, @PathParam("uid") String uid, MultivaluedMap<String, String> formParams) {
        // HoldSecurity Context
        DRAGONRIDERSecurityContextHolder.save(securityContext);
        if (!dragonrider.getRelicVault().exist(uid)) {
            String errMsg = new FeatureNotFoundException(uid).getMessage();
            return Response.status(Response.Status.NOT_FOUND).entity(errMsg).build();
       }

       // Flipping Strategy may expected some dedicated parameters if not present, will return 400
       ToggleContext flipExecCtx = new ToggleContext();
       for (String key : formParams.keySet()) {
           flipExecCtx.putString(key, formParams.getFirst(key));
       }
       try {
           boolean flipped = dragonrider.check(uid, flipExecCtx);
           return Response.ok(String.valueOf(flipped)).build();
       } catch(IllegalArgumentException iae) {
           String errMsg = "Invalid parameter " + iae.getMessage();
           return Response.status(Response.Status.BAD_REQUEST).entity(errMsg).build();
       }
       
    }
    
}

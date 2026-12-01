package org.dragonrider.web.api.resources;

import static org.dragonrider.web.DragonRiderWebConstants.RESOURCE_CACHE;
import static org.dragonrider.web.DragonRiderWebConstants.RESOURCE_FEATURES;
import static org.dragonrider.web.DragonRiderWebConstants.RESOURCE_GROUPS;
import static org.dragonrider.web.DragonRiderWebConstants.STORE_CLEAR;
import static org.dragonrider.web.DragonRiderWebConstants.STORE_CREATESCHEMA;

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

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.security.RolesAllowed;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import org.dragonrider.cache.DragonRiderCacheProxy;
import org.dragonrider.core.Feature;
import org.dragonrider.web.DragonRiderWebConstants;
import org.dragonrider.web.api.resources.domain.CacheApiBean;
import org.dragonrider.web.api.resources.domain.FeatureApiBean;
import org.dragonrider.web.api.resources.domain.RelicVaultApiBean;
import org.dragonrider.web.api.resources.domain.GroupDescApiBean;
import org.dragonrider.web.api.resources.domain.PropertyStoreApiBean;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

/**
 * WebResource representing the store.
 *
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 */
@Path("/dragonrider/store")
@Produces(MediaType.APPLICATION_JSON)
@RolesAllowed({DragonRiderWebConstants.ROLE_READ})
@Api(value = "/dragonrider/store")
public class RelicVaultResource extends AbstractResource {
    
    /**
     * Allows to retrieve feature by its id.
     * 
     * @param featId
     *            target feature identifier
     * @return feature is exist
     */
    @GET
    @ApiOperation(
            value= "Display information regarding to <b>Features</b>",
            notes= "other sub resources to be displayed",
            response=RelicVaultApiBean.class)
    @ApiResponses(@ApiResponse(code = 200, message= "status of current dragonrider bean"))
    @Produces(MediaType.APPLICATION_JSON)
    public RelicVaultApiBean get() {
        return new RelicVaultApiBean(dragonrider.getRelicVault());
    }
    
    @GET
    @Path("/" + RESOURCE_FEATURES)
    @Produces(MediaType.APPLICATION_JSON)
    @ApiOperation(value= "Display information regarding <b>Features</b>", response=FeatureApiBean.class)
    @ApiResponses(@ApiResponse(code = 200, message= "get all features"))
    public List < FeatureApiBean> readFeatures() {
        Feature[] storeContent = getRelicVault().readAll().values().toArray(new Feature[0]);
        List < FeatureApiBean > apiBean = new ArrayList<FeatureApiBean>();
        for (Feature feature : storeContent) {
            apiBean.add(new FeatureApiBean(feature));
        }
        return apiBean;
    }

    /**
     * Access groups part of the API.
     * 
     * @return groups resource
     */
    @GET
    @Path("/" + RESOURCE_GROUPS)
    @Produces(MediaType.APPLICATION_JSON)
    @ApiOperation(value= "Display information regarding <b>Groups</b>", response=GroupDescApiBean.class)
    @ApiResponses({@ApiResponse(code = 200, message="Groups resource", response=GroupDescApiBean.class)})
    public List < GroupDescApiBean > readGroups() {
        Map< String, Feature > features = getRelicVault().readAll();
        Map< String , GroupDescApiBean > groups = new HashMap<String, GroupDescApiBean>();
        if (features != null && !features.isEmpty()) {
            // Build groups from features
            for (Map.Entry<String,Feature> featureName : features.entrySet()) {
                String groupName = featureName.getValue().getGroup();
                // Add current group to list
                if (groupName != null && !groupName.isEmpty()) {
                    if (!groups.containsKey(groupName)) {
                        groups.put(groupName, new GroupDescApiBean(groupName, new ArrayList<String>()));
                    }
                    groups.get(groupName).getFeatures().add(featureName.getKey());
                }
            }
        }
        return new ArrayList<GroupDescApiBean>(groups.values());
    }
    
    @POST
    @Path("/" + STORE_CLEAR)
    @ApiOperation(value= "Delete all <b>Features</b> in store")
    @ApiResponses(@ApiResponse(code = 200, message= "status of current dragonrider bean", response=RelicVaultApiBean.class))
    @Produces(MediaType.APPLICATION_JSON)
    public RelicVaultApiBean clearFeatures() {
        getRelicVault().clear();
        return new RelicVaultApiBean(dragonrider.getRelicVault());
    }
    
    @POST
    @Path("/" + STORE_CREATESCHEMA)
    @ApiOperation(value= "Create underlying DB schema for store")
    @ApiResponses(@ApiResponse(code = 200, message= "status of current dragonrider bean", response=PropertyStoreApiBean.class))
    @Produces(MediaType.APPLICATION_JSON)
    public RelicVaultApiBean createSchema() {
        getRelicVault().createSchema();
        return new RelicVaultApiBean(dragonrider.getRelicVault());
    }
    
    /**
     * Allows to retrieve feature by its id.
     * 
     * @param featId
     *            target feature identifier
     * @return feature is exist
     */
    @GET
    @Path("/" + RESOURCE_CACHE)
    @Produces(MediaType.APPLICATION_JSON)
    @ApiOperation(value= "Display information related to <b>Cache</b>")
    @ApiResponses({ @ApiResponse(code = 200, message= "status of current dragonrider monitoring bean", response=CacheApiBean.class),
                    @ApiResponse(code = 404, message= "no cache content provided") })
    public Response getStatus() {
        DragonRiderCacheProxy cacheProxy = dragonrider.getCacheProxy();
        if (cacheProxy == null) {
            return Response.status(Response.Status.NOT_FOUND).entity("Current Store is not cached").build();
        }
        return Response.ok(new CacheApiBean(getRelicVault())).build();
    }
    
    /**
     * POST Operation to clean cache.
     */
    @POST
    @Path("/" + RESOURCE_CACHE)
    @Produces(MediaType.TEXT_PLAIN)
    @ApiOperation(value= "Clear Cache", response=Response.class)
    @ApiResponses({ @ApiResponse(code = 200, message= "cache is cleard"),
                    @ApiResponse(code = 404, message= "no cache content provided") })
    public Response clear() {
        DragonRiderCacheProxy cacheProxy = dragonrider.getCacheProxy();
        if (cacheProxy == null) {
            return Response.status(Response.Status.NOT_FOUND).entity("Current Store is not cached").build();
        }
        cacheProxy.getCacheManager().clearFeatures();
        return Response.ok("Cache has been cleared").build();
    }

}

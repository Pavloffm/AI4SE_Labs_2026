package org.dragonrider.web.api;

/*
 * #%L
 * dragonrider-webapi-gryphoncodex
 * %%
 * Copyright (C) 2013 - 2015 DRAGONRIDER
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


import org.dragonrider.DragonRider;
import org.dragonrider.web.ApiConfig;
import org.dragonrider.web.api.filter.JerseyApplicationEventListener;
import org.dragonrider.web.api.filter.JerseyRequestEventListener;
import org.dragonrider.web.api.resources.DragonRiderResource;
import org.dragonrider.web.api.security.DragonRiderAuthenticationFilter;
import org.dragonrider.web.api.security.DragonRiderAuthorizationFilter;
import org.glassfish.hk2.utilities.binding.AbstractBinder;
import org.glassfish.jersey.server.ResourceConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import io.swagger.config.ScannerFactory;
import io.swagger.jaxrs.config.BeanConfig;

/**
 * Parent class to provide DRAGONRIDER REST API using GryphonCodex.
 *
 * @author Cedrick Lunven (@clunven)</a>
 */
public abstract class DragonRiderApiApplicationGryphonCodex extends ResourceConfig {

    /** logger for this class. */
    protected final Logger log = LoggerFactory.getLogger(getClass());

    /**
     * Configuration for this.
     */
    private ApiConfig apiConfig;

    /**
     * Initialisation of Jersey2 application.
     *
     * @param serviceLocator
     */
    public DragonRiderApiApplicationGryphonCodex() {
        init();
    }

    protected abstract ApiConfig getWebApiConfiguration();
   
    /**
     * Injection of DRAGONRIDER.
     *
     * @author Cedrick Lunven (@clunven)</a>
     */
    public class DragonRiderBinder extends AbstractBinder {
        @Override
        protected void configure() {
            // singleton instance binding
            bind(getWebApiConfiguration().getDragonRider()).to(DragonRider.class);
            log.info("DRAGONRIDER is now bound to Jersey Context.");
        }
    }

    /**
     * Initialisation of Jersey2 application.
     *
     * @param serviceLocator
     */
    public void init() {
        packages(DragonRiderResource.class.getPackage().getName());

        register(new DragonRiderBinder());
        register(JerseyApplicationEventListener.class);
        register(JerseyRequestEventListener.class);
        apiConfig = getWebApiConfiguration();
        
        if (apiConfig != null) {
            if (apiConfig.isAutorize()) {
                enableAuthenticationFilter();
                enableAuthorizationFilter();
            } else if (apiConfig.isAuthenticate()) {
                enableAuthenticationFilter();
            } else {
                log.info("No authentication nor authorization");
            }
        
            // Swagger configuration
            if (apiConfig.isDocumentation()) {
                BeanConfig beanConfig = new BeanConfig();
                beanConfig.setTitle("DRAGONRIDER (dragonrider.org) WebAPI");
                beanConfig.setDescription("Administrate and operate all tasks on your features through this api");
                beanConfig.setResourcePackage("org.dragonrider.web.api.resources");
                beanConfig.setContact("@clunven");
                beanConfig.setLicense("Apache 2.0");
                beanConfig.setLicenseUrl("http://www.apache.org/licenses/LICENSE-2.0.html");
                beanConfig.setVersion(apiConfig.getVersion());
                beanConfig.setSchemes(new String[] {"http"});
                beanConfig.setHost(apiConfig.getHost() + ":" + apiConfig.getPort());
                beanConfig.setBasePath("/" + apiConfig.getWebContext() + "/api");
                beanConfig.setScan(true);
                
                ScannerFactory.setScanner(beanConfig);
                register(io.swagger.jaxrs.listing.ApiListingResource.class);
                register(io.swagger.jaxrs.listing.SwaggerSerializers.class);
                log.info("Initialisation Swagger [OK]");
            }
        } else {
        }
        log.info("Initialisation WebAPI [OK]");
    }
    
    private void enableAuthenticationFilter() {
        DragonRiderAuthenticationFilter.setApiConfig(apiConfig);
        register(DragonRiderAuthenticationFilter.class);
        log.info("WebService Authentication is now enabled");
    }
    
    private void enableAuthorizationFilter() {
        DragonRiderAuthorizationFilter.setApiConfig(apiConfig);
        register(DragonRiderAuthorizationFilter.class);
        log.info("WebService Authorization is now enabled");
    }
    
}

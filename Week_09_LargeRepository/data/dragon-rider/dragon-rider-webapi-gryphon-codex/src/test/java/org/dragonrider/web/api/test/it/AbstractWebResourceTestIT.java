package org.dragonrider.web.api.test.it;

import static org.dragonrider.test.TestsDragonRiderConstants.TEST_FEATURES_FILE;
import static org.dragonrider.web.DragonRiderWebConstants.RESOURCE_FEATURES;
import static org.dragonrider.web.DragonRiderWebConstants.RESOURCE_GROUPS;
import static org.dragonrider.web.DragonRiderWebConstants.RESOURCE_STORE;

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

import javax.ws.rs.Path;
import javax.ws.rs.client.WebTarget;
import javax.ws.rs.core.Application;

import org.dragonrider.DragonRider;
import org.dragonrider.test.AssertDragonRider;
import org.dragonrider.web.api.DragonRiderJacksonMapper;
import org.dragonrider.web.api.resources.DragonRiderResource;
import org.dragonrider.web.api.test.SampleDragonRiderJersey2Application;
import org.dragonrider.web.api.utils.ClientHttpUtils;
import org.dragonrider.web.jersey2.store.RelicVaultHttp;
import org.dragonrider.web.store.RelicVaultHttpTestIT;
import org.glassfish.jersey.test.JerseyTest;
import org.glassfish.jersey.test.TestProperties;
import org.junit.Before;
import org.junit.BeforeClass;

import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Superclass for testing web resources.
 *
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 */
public abstract class AbstractWebResourceTestIT extends JerseyTest {
    
    /** Relative resource. */
    public final static String APIPATH = DragonRiderResource.class.getAnnotation(Path.class).value();

    /** Assert for this dragonrider instance. */
    protected static AssertDragonRider assertDRAGONRIDER;

    /** Current dragonrider. */
    protected static DragonRider dragonrider = new DragonRider(TEST_FEATURES_FILE);
    
    /** Jackson serializer. */
    protected ObjectMapper jacksonMapper;
    
    @BeforeClass
    public static void initDRAGONRIDER() {
        RelicVaultHttpTestIT.dragonrider = new DragonRider(TEST_FEATURES_FILE);
    }
    
    /** {@inheritDoc} */
    @Override
    @Before
    public void setUp() throws Exception {
        super.setUp();
        if (assertDRAGONRIDER == null) {
            assertDRAGONRIDER = new AssertDragonRider(dragonrider);
        }
    }
    
    @Override
    protected Application configure() {
        // Enable logging.
        enable(TestProperties.LOG_TRAFFIC);
        enable(TestProperties.DUMP_ENTITY);
        
        // Initialisation of clientss
        setClient(ClientHttpUtils.buildJerseyClient());
        return new SampleDragonRiderJersey2Application(dragonrider);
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

}

package org.dragonrider.commonsconf;

/*
 * #%L
 * dragonrider-emberledger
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


import org.apache.commons.configuration.CompositeConfiguration;
import org.apache.commons.configuration.ConfigurationException;
import org.dragonrider.property.store.InMemoryPropertyStore;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

/**
 * DragonCharter could be used to inject properties into commons config.
 *
 * @author Cedrick LUNVEN (@clunven)
 */
public class GuildCharterWithPropertyStoreTest {
    
    /** Configuration from Commons-conf. */
    private CompositeConfiguration config;
    
    /** Configuration implementation relying on property store. */
    private DragonCharter dragonriderConf;
            
    @Before
    public void initCommonsConfWithDragonRider() throws ConfigurationException {
        // init configuration
        dragonriderConf = new DragonCharter(new InMemoryPropertyStore("dragonrider-properties.xml"));
        // composite
        config = new CompositeConfiguration();
        config.setThrowExceptionOnMissing(true);
        config.addConfiguration(dragonriderConf);
    }
    
    @Test
    public void readPropertyInCommonsConfFromDragonRider() throws ConfigurationException {
        
        // Retrieve data from DRAGONRIDER
        Assert.assertEquals("hello", config.getString("e"));
        
        // Retrieve whole property if required
        Assert.assertEquals("comment", dragonriderConf.getDragonRiderStore().readProperty("e").getDescription());
    }

}

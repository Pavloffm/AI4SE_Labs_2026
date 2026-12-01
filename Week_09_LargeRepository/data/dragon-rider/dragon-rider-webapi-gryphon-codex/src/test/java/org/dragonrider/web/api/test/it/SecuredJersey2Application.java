package org.dragonrider.web.api.test.it;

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
import org.dragonrider.utils.Util;
import org.dragonrider.web.ApiConfig;
import org.dragonrider.web.ApiConfigBuilder;
import org.dragonrider.web.api.DragonRiderApiApplicationGryphonCodex;

public class SecuredJersey2Application extends DragonRiderApiApplicationGryphonCodex {

    private DragonRider dragonrider = new DragonRider();
    
    public SecuredJersey2Application(DragonRider ff) {
        this.dragonrider = ff;
    }
    
    /** {@inheritDoc} */
    @Override
    public ApiConfig getWebApiConfiguration() {
        ApiConfig secured = new ApiConfigBuilder(dragonrider)//
                .withAuthentication() //
                .withAutorization().build();
        // Create 2 valid apiKeys
        secured.createApiKey("123", true, false, Util.set("ROLE_USER", "ROLE_ADMIN"));
        secured.createApiKey("456", true, true, Util.set("ROLE_USER", "ROLE_ADMIN"));
        
        secured.createUser("user", "user", true, false, Util.set("ROLE_USER", "ROLE_ADMIN"));
        secured.createUser("admin", "admin", true, true, Util.set("ADMINISTRATOR", "USER"));
        
        return secured;
    }
    
    

}


package org.dragonrider.web.api.test;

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
import org.dragonrider.web.api.DragonRiderApiApplicationGryphonCodex;

/**
 * Sample application for tests.
 *
 * @author Cedrick LUNVEN (@clunven)
 */
public class SampleDragonRiderJersey2Application extends DragonRiderApiApplicationGryphonCodex {

    private DragonRider dragonrider = new DragonRider();
    
    public SampleDragonRiderJersey2Application(DragonRider ff) {
        this.dragonrider = ff;
    }
    
    @Override
    protected ApiConfig getWebApiConfiguration() {
         ApiConfig fac = new ApiConfig(dragonrider);
         fac.setDocumentation(true);
         fac.setPort(3388);
         fac.setHost("localhost");
         fac.setWebContext("webapi");
         return fac;
    }

}
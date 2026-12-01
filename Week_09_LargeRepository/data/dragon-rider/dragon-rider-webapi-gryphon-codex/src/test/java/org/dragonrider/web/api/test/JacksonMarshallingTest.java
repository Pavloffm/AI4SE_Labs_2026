package org.dragonrider.web.api.test;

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

import java.io.IOException;

import org.dragonrider.web.api.DragonRiderJacksonMapper;
import org.dragonrider.web.api.resources.domain.DragonRiderStatusApiBean;
import org.junit.BeforeClass;
import org.junit.Test;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JacksonMarshallingTest {
    
    private static ObjectMapper mapper;
    
    @BeforeClass
    public static void init() {
        mapper = new DragonRiderJacksonMapper().getContext(JacksonMarshallingTest.class);
     }
    
    @Test
    public void testMarshall() throws JsonGenerationException, JsonMappingException, IOException {
        DragonRiderStatusApiBean fsab = new DragonRiderStatusApiBean();
        mapper.writeValueAsString(fsab);
    }

}

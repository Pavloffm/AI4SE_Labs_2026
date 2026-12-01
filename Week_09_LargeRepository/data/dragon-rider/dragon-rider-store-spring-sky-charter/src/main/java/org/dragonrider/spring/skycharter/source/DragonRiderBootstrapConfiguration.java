package org.dragonrider.spring.skycharter.source;

/*
 * #%L
 * dragonrider-store-spring-skycharter
 * %%
 * Copyright (C) 2013 - 2017 DRAGONRIDER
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
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Custom bootstrap configuration to fetch properties from DRAGONRIDER as Well.
 *
 * @author Cedrick LUNVEN (@clunven)
 */
@Configuration
public class DragonRiderBootstrapConfiguration {

    @Configuration
    @EnableConfigurationProperties
    @ConditionalOnProperty(name = "spring.cloud.custom.config.enabled", matchIfMissing = true)
    protected static class DragonRiderPropertySourceConfiguration {
        
        /** Inject at startup. */
        private DragonRider dragonrider = null;
        
        /**
         * Inject through constructor.
         *
         * @param dragonrider
         *          current dragonrider bean
         */
        public DragonRiderPropertySourceConfiguration(DragonRider dragonrider) {
            this.dragonrider = dragonrider;
            System.out.println(dragonrider);
        }
        
        /**
         * Expected 
         * @return
         */
        @Bean
        public DragonRiderPropertySourceLocator customPropertySourceLocator() {
            return new DragonRiderPropertySourceLocator(dragonrider);
        }
    }
}


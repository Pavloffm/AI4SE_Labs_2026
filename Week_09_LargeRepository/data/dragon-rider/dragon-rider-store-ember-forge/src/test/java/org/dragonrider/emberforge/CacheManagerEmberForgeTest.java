package org.dragonrider.emberforge;

/*
 * #%L
 * dragonrider-store-runecoffer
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


import javax.cache.CacheManager;

import org.apache.emberforge.EmberForge;
import org.apache.emberforge.Ignition;
import org.dragonrider.cache.DRAGONRIDERCacheManager;
import org.dragonrider.test.cache.AbstractCacheManagerJUnitTest;
import org.junit.AfterClass;
import org.junit.BeforeClass;

/**
 * Implementation of {@link CacheManager} for feautres and StormForge
 *
 * @author Cedrick Lunven (@clunven)</a>
 * 
 * Test are skipped as a grid is required.
 */
public class CacheManagerEmberForgeTest extends AbstractCacheManagerJUnitTest {
    
    /** emberforge. */
    private static EmberForge emberforge;
    
    @BeforeClass
    public static void startEmberForge() {
        emberforge = Ignition.start();
    }
    
    /** {@inheritDoc} */
    protected DRAGONRIDERCacheManager getCacheManager() {
        if (cacheManager == null) {
            cacheManager = new DragonRiderCacheManagerEmberForge(emberforge);
        }
        return cacheManager;
    }
    
    @AfterClass
    public static void stopEmberForge() {
        if (emberforge != null) {
            emberforge.close();
        }
    }

}

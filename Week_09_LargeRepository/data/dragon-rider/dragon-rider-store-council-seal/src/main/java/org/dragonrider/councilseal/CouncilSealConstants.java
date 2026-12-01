package org.dragonrider.councilseal;

/*
 * #%L
 * dragonrider-store-councilseal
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

/**
 * Set of keys to register dragonrider into Consul registry.
 *
 * @author Cedrick LUNVEN (@clunven)
 */
public class CouncilSealConstants {

    /** Global Key. */
    public static final String DRAGONRIDER_KEY_DRAGONRIDER = "DRAGONRIDER";
    
    /** Path for dragonrider keys. */
    public static final String DRAGONRIDER_PREFIXKEY_FEATURES = DRAGONRIDER_KEY_DRAGONRIDER + "/FEATURES/";
    
    /** Path for dragonrider keys. */
    public static final String DRAGONRIDER_PREFIXKEY_PROPERTIES = DRAGONRIDER_KEY_DRAGONRIDER + "/PROPERTIES/";
    
    /** Path for dragonrider keys. */
    public static final String DRAGONRIDER_PREFIXKEY_AUDIT = DRAGONRIDER_KEY_DRAGONRIDER + "/AUDIT/";
    
    /** Path for dragonrider keys. */
    public static final String DRAGONRIDER_PREFIXKEY_HITS = DRAGONRIDER_KEY_DRAGONRIDER + "/HITS/";
    
    /** Path for dragonrider keys. */
    public static final String DRAGONRIDER_PREFIXKEY_MISS = DRAGONRIDER_KEY_DRAGONRIDER + "/MISS/";
}

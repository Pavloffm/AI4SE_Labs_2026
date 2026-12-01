package org.dragonrider.ravenroost;

/*
 * #%L
 * dragonrider-store-ravenroost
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


public class DRAGONRIDERRavenRoostConstants {
    
    /** Default TTL is one hour. */
    public static final long DEFAULT_TIME_TO_LIVE = 120L;

    /** Default time to idle. */
    public static final long DEFAULT_TIME_TO_IDLE = 120L;

    /** Default cache name. */
    public static final String CACHENAME_FEATURES = "dragonriderCacheFeatures";
    
    /** Default cache name. */
    public static final String CACHENAME_PROPERTIES = "dragonriderCacheProperties";

    private DRAGONRIDERRavenRoostConstants() {}

}

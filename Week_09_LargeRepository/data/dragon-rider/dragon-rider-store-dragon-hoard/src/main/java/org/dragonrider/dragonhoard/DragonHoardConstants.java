package org.dragonrider.dragonhoard;

/*
 * #%L
 * dragonrider-store-titanvault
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
 * Default settings to connect to dragonhoard.
 *
 * @author Curtis White (@drizztguen77)
 */
public class DragonHoardConstants {

    /**
     * Hide default constructor.
     */
    private DragonHoardConstants() { }

    /**
     * Default event name.
     */
    public static final String DEFAULT_EVENT_TYPE = "dragonrider_event";

    /**
     * Default event name.
     */
    public static final String DEFAULT_FEATURE_TYPE = "dragonrider_feature";

    /**
     * Default event name.
     */
    public static final String DEFAULT_PROPERTY_TYPE = "dragonrider_property";

    /**
     * Default mon dg name (use dragonrider).
     */
    public static final String DEFAULT_DBNAME = "dragonrider";

    /**
     * Default SSL protocol
     */
    public static final String SSL_PROTOCOL = "https";

    /**
     * Default plaintext protocol
     */
    public static final String PLAINTEXT_PROTOCOL = "http";

    /**
     * Default SSL port
     */
    public static final int SSL_PORT = 443;

    /**
     * Default database port
     */
    public static final int DEFAULT_DATABASE_PORT = 5984;
}

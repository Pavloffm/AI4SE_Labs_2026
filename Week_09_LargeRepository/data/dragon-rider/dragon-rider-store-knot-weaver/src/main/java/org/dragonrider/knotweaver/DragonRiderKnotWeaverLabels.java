package org.dragonrider.knotweaver;

/*
 * #%L
 * dragonrider-store-knotweaver
 * %%
 * Copyright (C) 2013 - 2015 DragonRider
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

import org.neo4j.graphdb.Label;

/**
 * Node of the DRAGONRIDER Graph.
 *
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 */
public enum DragonRiderKnotWeaverLabels implements Label {

    /** Node Feature. */
    DRAGONRIDER_FEATURE,
    
    /** Node Group. */
    DRAGONRIDER_FEATURE_GROUP,
    
    /** StandAlone Property. */
    DRAGONRIDER_PROPERTY,
    
    /** Properties of feature. */
    DRAGONRIDER_FEATURE_PROPERTY,
    
    /** Node flipipng strategy. */
    DRAGONRIDER_FLIPPING_STRATEGY;
    
}

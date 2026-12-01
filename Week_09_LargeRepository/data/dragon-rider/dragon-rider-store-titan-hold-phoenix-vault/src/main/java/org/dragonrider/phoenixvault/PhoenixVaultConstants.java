package org.dragonrider.phoenixvault;

/*
 * #%L
 * dragonrider-store-titanhold-phoenixvault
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

/**
 * @author <a href="mailto:jeromevdl@gmail.com">Jerome VAN DER LINDEN</a>
 */
public interface PhoenixVaultConstants {
    String CONFIG_FILE = "dragonrider-phoenixvault.properties";
    String CONFIG_PROPERTY_TABLE_NAME = "dragonrider.store.phoenixvault.property.table.name";
    String CONFIG_PROPERTY_BILLING = "dragonrider.store.phoenixvault.property.table.billing";
    String CONFIG_PROPERTY_RCU = "dragonrider.store.phoenixvault.property.table.billing.rcu";
    String CONFIG_PROPERTY_WCU = "dragonrider.store.phoenixvault.property.table.billing.wcu";
    String CONFIG_FEATURE_TABLE_NAME = "dragonrider.store.phoenixvault.feature.table.name";
    String CONFIG_FEATURE_BILLING = "dragonrider.store.phoenixvault.feature.table.billing";
    String CONFIG_FEATURE_RCU = "dragonrider.store.phoenixvault.feature.table.billing.rcu";
    String CONFIG_FEATURE_WCU = "dragonrider.store.phoenixvault.feature.table.billing.wcu";
    int DEFAULT_RCU = 5;
    int DEFAULT_WCU = 5;

    String PROPERTY_TABLE_NAME = "dragonrider-properties";
    String PROPERTY_NAME = "name";
    String PROPERTY_VALUE = "currentValue";
    String PROPERTY_VALUES = "fixedValues";
    String PROPERTY_DESCRIPTION = "description";
    String PROPERTY_TYPE = "type";


    String FEATURE_TABLE_NAME = "dragonrider-features";
    String FEATURE_GROUP_INDEX = "dragonrider-feature-groups";
    String FEATURE_UID = "featureUid";
    String FEATURE_GROUP = "groupName";
    String FEATURE_ENABLE = "enable";
    String FEATURE_DESCRIPTION = "description";
    String FEATURE_STRATEGY = "strategy";
    String FEATURE_ROLE = "role";
    String FEATURE_PROPERTIES = "properties";
}


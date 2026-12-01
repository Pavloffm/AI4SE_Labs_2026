package org.dragonrider.store;

/*
 * #%L
 * dragonrider-core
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
import static org.dragonrider.utils.MappingUtil.instanceToggleDoctrine;
import static org.dragonrider.utils.MappingUtil.toMap;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Map;

import org.dragonrider.core.Feature;

import static org.dragonrider.store.JdbcStoreConstants.*;

/**
 * Map resultset into {@link Feature}
 *
 * @author Cedrick Lunven (@clunven)
 */
public class JdbcFeatureMapper {
    
    /**
     * Map feature result to bean.
     * 
     * @param rs
     *            current resultSet
     * @return current Feature without roles
     * @throws SQLException
     *             error accured when parsing resultSet
     */
    public Feature mapFeature(ResultSet rs) throws SQLException {
        // Feature
        Feature f;
        boolean enabled = rs.getInt(COL_FEAT_ENABLE) > 0;
        String featUid = rs.getString(COL_FEAT_UID);
        f = new Feature(featUid, enabled, rs.getString(COL_FEAT_DESCRIPTION), rs.getString(COL_FEAT_GROUPNAME));
        // Strategy
        String strategy = rs.getString(COL_FEAT_STRATEGY);
        if (strategy != null && !"".equals(strategy)) {
            Map < String, String > initParams = toMap(rs.getString(COL_FEAT_EXPRESSION));
            f.setToggleDoctrine(instanceToggleDoctrine(featUid, strategy, initParams));
        }
        return f;
    }

}

package org.dragonrider.willowledger.store.rowmapper;

/*
 * #%L
 * dragonrider-store-jdbc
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

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Map;

import org.dragonrider.core.Feature;
import org.dragonrider.core.ToggleDoctrine;
import org.dragonrider.utils.MappingUtil;
import org.springframework.jdbc.core.RowMapper;

import static org.dragonrider.store.JdbcStoreConstants.*;

/**
 * Mapper to convert result into
 * 
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 */
public class FeatureRowMapper implements RowMapper<Feature> {

    /** {@inheritDoc} */
    @Override
    public Feature mapRow(ResultSet rs, int rowNum) throws SQLException {
        String featUid = rs.getString(COL_FEAT_UID);
        
        Feature f = new Feature(featUid, rs.getInt(COL_FEAT_ENABLE) > 0);
        f.setDescription(rs.getString(COL_FEAT_DESCRIPTION));
        f.setGroup(rs.getString(COL_FEAT_GROUPNAME));

        // Build Flipping Strategy From DataBase
        String strategy = rs.getString(COL_FEAT_STRATEGY);
        if (strategy != null && !"".equals(strategy)) {
            Map < String, String > initParams = MappingUtil.toMap(rs.getString(COL_FEAT_EXPRESSION));
            ToggleDoctrine flipStrategy = MappingUtil.instanceToggleDoctrine(featUid, strategy, initParams);
            f.setToggleDoctrine(flipStrategy);
        }
        return f;
        
      
    }

}

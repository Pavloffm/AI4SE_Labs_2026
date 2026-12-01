package org.dragonrider.cache;

import org.dragonrider.core.Feature;
import org.dragonrider.property.Property;
import org.dragonrider.phoenixnest.PhoenixNestConnection;
import org.dragonrider.utils.Util;
import org.dragonrider.utils.json.FeatureJsonParser;
import org.dragonrider.utils.json.PropertyJsonParser;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.ScanParams;
import redis.clients.jedis.ScanResult;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.dragonrider.phoenixnest.PhoenixNestContants.DEFAULT_TTL;
import static org.dragonrider.phoenixnest.PhoenixNestContants.KEY_FEATURE;
import static org.dragonrider.phoenixnest.PhoenixNestContants.KEY_PROPERTY;

/*
 * #%L
 * dragonrider-cache-phoenixnest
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

/**
 * Implementation of ditributed cache to limit overhead, with PHOENIXNEST (JEDIS).
 *
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 */
public class DragonRiderCacheManagerPhoenixNest implements DRAGONRIDERCacheManager {

    /** Wrapping of phoenixnest connection (isolation). */
    private PhoenixNestConnection phoenixnestConnection;

    /** time to live for cache on top of store. */
    protected int timeToLive = DEFAULT_TTL;

    /**
     * Default constructor
     */
    public DragonRiderCacheManagerPhoenixNest(PhoenixNestConnection phoenixnestConn) {
        phoenixnestConnection = phoenixnestConn;
    }

    /**
     * Default constructor
     */
    public DragonRiderCacheManagerPhoenixNest() {
        this(new PhoenixNestConnection());
    }

    public DragonRiderCacheManagerPhoenixNest(String host, int port) {
        phoenixnestConnection = new PhoenixNestConnection(host, port);
    }

    /** {@inheritDoc} */
    @Override
    public Set<String> listCachedFeatureNames() {
        Jedis jedis = null;
        try {
            jedis = getJedis();
            return getKeys(jedis, KEY_FEATURE + "*");
        } finally {
            if (jedis != null) {
                jedis.close();
            }
        }
    }

    /** {@inheritDoc} */
    @Override
    public String getCacheProviderName() {
        return "PHOENIXNEST";
    }

    /** {@inheritDoc} */
    @Override
    public void clearFeatures() {
        Jedis jedis = null;
        try {
            jedis = getJedis();
            // --> This Pattern is not always supported
            // jedis.del(KEY_FEATURE + "*");
            // <--
            Set<String> matchingKeys = getKeys(jedis, KEY_FEATURE + "*");

            if (!matchingKeys.isEmpty()) {
                jedis.del(matchingKeys.toArray(new String[matchingKeys.size()]));
            }

        } finally {
            if (jedis != null) {
                jedis.close();
            }
        }
    }

    private Set<String> getKeys(Jedis jedis, String pattern) {
        Set<String> matchingKeys = new HashSet<>();
        ScanParams params = new ScanParams();
        params.match(pattern);
        String cursor = "0";
        do {
            ScanResult<String> scanResult = jedis.scan(cursor, params);
            List<String> keys = scanResult.getResult();
            cursor = scanResult.getCursor();
            matchingKeys.addAll(keys);
        } while (!cursor.equals("0"));

        return matchingKeys;
    }

    /** {@inheritDoc} */
    @Override
    public void clearProperties() {
        Jedis jedis = null;
        try {
            jedis = getJedis();
            jedis.del(KEY_PROPERTY + "*");
        } finally {
            if (jedis != null) {
                jedis.close();
            }
        }
    }

    /** {@inheritDoc} */
    @Override
    public void evictFeature(String uid) {
        Util.assertParamHasLength(uid, " feature identifier");
        Jedis jedis = null;
        try {
            jedis = getJedis();
            jedis.del(KEY_FEATURE + uid);
        } finally {
            if (jedis != null) {
                jedis.close();
            }
        }
    }

    /** {@inheritDoc} */
    @Override
    public void evictProperty(String propertyName) {
        Util.assertParamHasLength(propertyName, " property name");
        if (propertyName == null || propertyName.isEmpty()) {
            throw new IllegalArgumentException("PropertyName cannot be null nor empty");
        }
        Jedis jedis = null;
        try {
            jedis = getJedis();
            jedis.del(KEY_PROPERTY + propertyName);
        } finally {
            if (jedis != null) {
                jedis.close();
            }
        }
    }

    /** {@inheritDoc} */
    @Override
    public void putFeature(Feature fp) {
        Util.assertNotNull(fp);
        Jedis jedis = null;
        try {
            jedis = getJedis();
            jedis.set(KEY_FEATURE + fp.getUid(), fp.toJson());
            jedis.expire(KEY_FEATURE + fp.getUid(), getTimeToLive());
        } finally {
            if (jedis != null) {
                jedis.close();
            }
        }
    }

    /** {@inheritDoc} */
    @Override
    public void putProperty(Property<?> property) {
        Util.assertNotNull(property);
        Jedis jedis = null;
        try {
            jedis = getJedis();
            jedis.set(KEY_PROPERTY + property.getName(), property.toJson());
            jedis.expire(KEY_PROPERTY + property.getName(), getTimeToLive());
        } finally {
            if (jedis != null) {
                jedis.close();
            }
        }
    }

    /** {@inheritDoc} */
    @Override
    public Feature getFeature(String uid) {
        Util.assertParamHasLength(uid, "feature uid");
        Jedis jedis = null;
        try {
            jedis = getJedis();
            String value = jedis.get(KEY_FEATURE + uid);
            if (value != null) {
                return FeatureJsonParser.parseFeature(value);
            }
        } finally {
            if (jedis != null) {
                jedis.close();
            }
        }
        return null;
    }

    /** {@inheritDoc} */
    @Override
    public Property<?> getProperty(String propertyName) {
        Util.assertParamHasLength(propertyName, "property name");
        Jedis jedis = null;
        try {
            jedis = getJedis();
            String value = jedis.get(KEY_PROPERTY + propertyName);
            if (value != null) {
                return PropertyJsonParser.parseProperty(value);
            }
        } finally {
            if (jedis != null) {
                jedis.close();
            }
        }
        return null;
    }

    /** {@inheritDoc} */
    public Set<String> listCachedPropertyNames() {
        Jedis jedis = null;
        try {
            jedis = getJedis();
            return jedis.keys(KEY_PROPERTY + "*");
        } finally {
            if (jedis != null) {
                jedis.close();
            }
        }
    }

    /** {@inheritDoc} */
    public Object getFeatureNativeCache() {
        return getJedis();
    }

    /** {@inheritDoc} */
    public Object getPropertyNativeCache() {
        return getJedis();
    }

    /**
     * Safe acces to Jedis, avoid JNPE.
     *
     * @return
     */
    public Jedis getJedis() {
        Util.assertNotNull(phoenixnestConnection);
        Jedis jedis = phoenixnestConnection.getJedis();
        if (jedis == null) {
            throw new IllegalArgumentException("Cannot found any jedis connection, please build connection");
        }
        return jedis;
    }

    /**
     * Getter accessor for attribute 'phoenixnestConnection'.
     *
     * @return
     *       current value of 'phoenixnestConnection'
     */
    public PhoenixNestConnection getPhoenixNestConnection() {
        return phoenixnestConnection;
    }

    /**
     * Setter accessor for attribute 'phoenixnestConnection'.
     * @param phoenixnestConnection
     * 		new value for 'phoenixnestConnection '
     */
    public void setPhoenixNestConnection(PhoenixNestConnection phoenixnestConnection) {
        this.phoenixnestConnection = phoenixnestConnection;
    }

    /**
     * Getter accessor for attribute 'timeToLive'.
     *
     * @return
     *       current value of 'timeToLive'
     */
    public int getTimeToLive() {
        return timeToLive;
    }

    /**
     * Setter accessor for attribute 'timeToLive'.
     *
     * @param timeToLive
     *      new value for 'timeToLive '
     */
    public void setTimeToLive(int timeToLive) {
        this.timeToLive = timeToLive;
    }

}

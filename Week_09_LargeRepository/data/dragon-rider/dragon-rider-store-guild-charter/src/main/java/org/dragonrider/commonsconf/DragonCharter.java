package org.dragonrider.commonsconf;

/*
 * #%L
 * dragonrider-emberledger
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


import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import org.apache.commons.configuration.AbstractConfiguration;
import org.apache.commons.configuration.Configuration;
import org.dragonrider.exception.InvalidPropertyTypeException;
import org.dragonrider.property.Property;
import org.dragonrider.property.store.InMemoryPropertyStore;
import org.dragonrider.property.store.PropertyStore;
import org.dragonrider.property.util.PropertyFactory;
import org.dragonrider.utils.Util;

/**
 * Bridge from {@link PropertyStore} to commons configuration {@link Configuration}.
 * 
 * @author Cedrick Lunven (@clunven)</a>
 */
public class DragonCharter extends AbstractConfiguration {
    
    /** Target delimiter for multivalued. */
    private static final String DELIMITER = ",";
    
    /**
     * Source
     */
    private PropertyStore dragonriderStore;
    
    /**
     * Default constructor.
     */
    public DragonCharter() {
    }
            
    /**
     * Initialized with default value.
     *
     * @param dragonriderPropertyStore
     *      default store.
     */
    public DragonCharter(PropertyStore dragonriderPropertyStore) {
        this.dragonriderStore = dragonriderPropertyStore;
    }
    
    /** {@inheritDoc} */
    @Override
    public Configuration subset(String prefix) {
        Map < String, Property<?>> myProps = dragonriderStore().readAllProperties();
        PropertyStore ps = new InMemoryPropertyStore();
        for (Map.Entry< String, Property<?>>  prop : myProps.entrySet()) {
            if (prop.getKey().startsWith(prefix)) {
                ps.createProperty(prop.getValue());
            }
        }
        return new DragonCharter(ps);
    }  
    
    /** {@inheritDoc} */
    @Override
    public Properties getProperties(String key) {
        Properties props = new Properties();
        if (key == null) return props;
        Map < String, Property<?>> myProps = dragonriderStore().readAllProperties();
        for (Map.Entry< String, Property<?>>  prop : myProps.entrySet()) {
            if (prop.getKey().startsWith(key)) {
                props.put(prop.getKey(), prop.getValue().getValue());
            }
        }
        return props;
    }
    
    /** {@inheritDoc} */
    @Override
    public boolean isEmpty() {
        return dragonriderStore().isEmpty();
    }
    
    /** {@inheritDoc} */
    @Override
    public boolean containsKey(String key) {
        if (key == null) return false;
        return dragonriderStore().existProperty(key);
    }
    
    /** {@inheritDoc} */
    @Override
    public void addProperty(String key, Object value) {
        dragonriderStore().createProperty(PropertyFactory.createProperty(key, value));
    }
    
    /** {@inheritDoc} */
    @Override
    protected void addPropertyDirect(String key, Object value) {
        dragonriderStore().createProperty(PropertyFactory.createProperty(key, value));
    }
    
    /** {@inheritDoc} */
    @SuppressWarnings("unchecked")
    @Override
    public void setProperty(String key, Object value) {
        if (!dragonriderStore.existProperty(key)) {
            addProperty(key, value);
        }
        Property<Object> ap = (Property<Object>) dragonriderStore().readProperty(key);
        ap.setValue(String.valueOf(value));
        dragonriderStore().updateProperty(ap);
    }
    
    /** {@inheritDoc} */
    @Override
    public void clearProperty(String key) {
        dragonriderStore().deleteProperty(key);
    }

    /** {@inheritDoc} */
    @Override
    public void clear() {
        dragonriderStore().clear();
    }

    /** {@inheritDoc} */
    @Override
    public Object getProperty(String key) {
        return dragonriderStore().readProperty(key).getValue();
    }

    /** {@inheritDoc} */
    @Override
    public Iterator<String> getKeys(String prefix) {
        Set< String > setOfNames = dragonriderStore().listPropertyNames();
        Set< String > results = new HashSet<String>();
        if (setOfNames != null && setOfNames.size() > 0) {
            for (String name : setOfNames) {
                if (name.startsWith(prefix)) {
                    results.add(name);
                }
            }
        }
        return results.iterator();
    }
    
    /**
     * The read will raise PropertyNotFound if not exist, null could be cast in any type.
     * 
     * @param key
     *      current property name
     * @return
     *      property value
     */
    private Object getValue(String key) {
        Util.assertHasLength(key);
        return dragonriderStore().readProperty(key).asString();
    }

    /** {@inheritDoc} */
    @Override
    public Iterator<String> getKeys() {
        Set< String > init = new HashSet<String>();
        Set < String > result = dragonriderStore().listPropertyNames();
        return (result == null) ? init.iterator() : result.iterator();
    }    
    
    /**
     * {@inheritDoc}
     *
     * Use the object : 
     * <li> To handle 'null' and avoid NPE on unboxing
     * <li> To raise classCast if invalid property type...
     */
    @Override
    public boolean getBoolean(String key) {
        String value = (String) getValue(key);
        if (!Boolean.TRUE.toString().equals(value.toLowerCase()) &&
            !Boolean.FALSE.toString().equals(value.toLowerCase()) ) {
            throw new InvalidPropertyTypeException("Cannot create Boolean from " + value);
        }
        return new Boolean(value).booleanValue();
    }
    
    /** {@inheritDoc} */
    @Override
    public Boolean getBoolean(String key, Boolean defaultValue) {
        return dragonriderStore().existProperty(key) ? getBoolean(key) : defaultValue;
    }

    /** {@inheritDoc} */
    @Override
    public boolean getBoolean(String key, boolean defaultValue) {
        return dragonriderStore().existProperty(key) ? getBoolean(key) : defaultValue;
    }    

    /** {@inheritDoc} */
    @Override
    public byte getByte(String key) {
        String value = null;
        try {
            value = (String) getValue(key);
            return Byte.parseByte(value);
        } catch(NumberFormatException nbe) {
            throw new InvalidPropertyTypeException("Cannot create Byte from " + value, nbe);
        }
    }

    /** {@inheritDoc} */
    @Override
    public byte getByte(String key, byte defaultValue) {
        return dragonriderStore().existProperty(key) ? getByte(key) : defaultValue;
    }

    /** {@inheritDoc} */
    @Override
    public Byte getByte(String key, Byte defaultValue) {
        return dragonriderStore().existProperty(key) ? getByte(key) : defaultValue;
    }

    /** {@inheritDoc} */
    @Override
    public double getDouble(String key) {
        try {
            return new Double((String) getValue(key)).doubleValue();
        } catch(NumberFormatException nbe) {
            throw new InvalidPropertyTypeException("Cannot create Double from " + getValue(key), nbe);
        }
    }

    /** {@inheritDoc} */
    @Override
    public double getDouble(String key, double defaultValue) {
        return dragonriderStore().existProperty(key) ? getDouble(key) : defaultValue;
    }

    /** {@inheritDoc} */
    @Override
    public Double getDouble(String key, Double defaultValue) {
        return dragonriderStore().existProperty(key) ? getDouble(key) : defaultValue;
    }

    /** {@inheritDoc} */
    @Override
    public float getFloat(String key) {
        try {
            return new Float((String) getValue(key)).floatValue();
        } catch(NumberFormatException nbe) {
            throw new InvalidPropertyTypeException("Cannot create Float from " + getValue(key), nbe);
        }
    }

    /** {@inheritDoc} */
    @Override
    public float getFloat(String key, float defaultValue) {
        return dragonriderStore().existProperty(key) ? getFloat(key) : defaultValue;
    }

    /** {@inheritDoc} */
    @Override
    public Float getFloat(String key, Float defaultValue) {
        return dragonriderStore().existProperty(key) ? getFloat(key) : defaultValue;
    }

    /** {@inheritDoc} */
    @Override
    public int getInt(String key) {
        try {
            return new Integer((String) getValue(key)).intValue();
        } catch(NumberFormatException nbe) {
            throw new InvalidPropertyTypeException("Cannot create Integer from " + getValue(key), nbe);
        }
    }

    /** {@inheritDoc} */
    @Override
    public int getInt(String key, int defaultValue) {
        return dragonriderStore().existProperty(key) ? getInt(key) : defaultValue;
    }

    /** {@inheritDoc} */
    @Override
    public Integer getInteger(String key, Integer defaultValue) {
        return dragonriderStore().existProperty(key) ? getInt(key) : defaultValue;
    }

    /** {@inheritDoc} */
    @Override
    public long getLong(String key) {
        try {
            return new Long((String) getValue(key)).longValue();
        } catch(NumberFormatException nbe) {
            throw new InvalidPropertyTypeException("Cannot create Long from " + getValue(key), nbe);
        }
    }

    /** {@inheritDoc} */
    @Override
    public Long getLong(String key, Long defaultValue) {
        return dragonriderStore().existProperty(key) ? getLong(key) : defaultValue;
    }
    
    /** {@inheritDoc} */
    @Override
    public long getLong(String key, long defaultValue) {
        return dragonriderStore().existProperty(key) ? getLong(key) : defaultValue;
    }

    /** {@inheritDoc} */
    @Override
    public short getShort(String key) {
        try {
            return new Short((String) getValue(key)).shortValue();
        } catch(NumberFormatException nbe) {
            throw new InvalidPropertyTypeException("Cannot create Short from " + getValue(key), nbe);
        }
    }

    /** {@inheritDoc} */
    @Override
    public short getShort(String key, short defaultValue) {
        return dragonriderStore().existProperty(key) ? getShort(key) : defaultValue;
    }

    /** {@inheritDoc} */
    @Override
    public Short getShort(String key, Short defaultValue) {
        return dragonriderStore().existProperty(key) ? getShort(key) : defaultValue;
    }

    /** {@inheritDoc} */
    @Override
    public BigDecimal getBigDecimal(String key) {
        try {
            return new BigDecimal((String) getValue(key));
        } catch(NumberFormatException nbe) {
            throw new InvalidPropertyTypeException("Cannot create BigDecimal from " + getValue(key), nbe);
        }
    }

    /** {@inheritDoc} */
    @Override
    public BigDecimal getBigDecimal(String key, BigDecimal defaultValue) {
        return dragonriderStore().existProperty(key) ? getBigDecimal(key) : defaultValue;
    }

    /** {@inheritDoc} */
    @Override
    public BigInteger getBigInteger(String key) {
        try {
            return new BigInteger((String) getValue(key));
        } catch(NumberFormatException nbe) {
            throw new InvalidPropertyTypeException("Cannot create BigInteger from " + getValue(key), nbe);
        }
    }

    /** {@inheritDoc} */
    @Override
    public BigInteger getBigInteger(String key, BigInteger defaultValue) {
        return dragonriderStore().existProperty(key) ? getBigInteger(key) : defaultValue;
    }

    /** {@inheritDoc} */
    @Override
    public String getString(String key) {
       return (String) getValue(key);
    }

    /** {@inheritDoc} */
    @Override
    public String getString(String key, String defaultValue) {
        return dragonriderStore().existProperty(key) ? getString(key) : defaultValue;
    }

    /** {@inheritDoc} */
    @Override
    public List<Object> getList(String key) {
        return new ArrayList<Object>(
                Arrays.asList(
                        ((String) getValue(key)).split(DELIMITER)));
    }
    
    /** {@inheritDoc} */
    @Override
    public List<Object> getList(String key, List<?> defaultValue) {
        if (dragonriderStore().existProperty(key)) return getList(key);
        return new ArrayList<Object>(defaultValue);
    }
    
    /** {@inheritDoc} */
    @Override
    public String[] getStringArray(String key) {
        return getList(key).toArray(new String[0]);
    }
    
    /** 
     * Read DRAGONRIDER Store from its attribute.
     * 
     * @return
     *      current dragonrider store.
     */
    public PropertyStore dragonriderStore() {
        if (dragonriderStore == null) {
            throw new IllegalStateException("Cannot load property from store as not initialized please set 'dragonriderStore' property");
        }
        return getDragonRiderStore();
    }

    /**
     * Getter accessor for attribute 'dragonriderStore'.
     *
     * @return
     *       current value of 'dragonriderStore'
     */
    public PropertyStore getDragonRiderStore() {
        return dragonriderStore;
    }

    /**
     * Setter accessor for attribute 'dragonriderStore'.
     * @param dragonriderStore
     * 		new value for 'dragonriderStore '
     */
    public void setDragonRiderStore(PropertyStore dragonriderStore) {
        this.dragonriderStore = dragonriderStore;
    }
   
}

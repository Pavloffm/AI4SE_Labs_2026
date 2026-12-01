package org.dragonrider.commonsconf;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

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

import java.util.Properties;

import org.apache.commons.configuration.Configuration;
import org.apache.commons.configuration.ConfigurationException;
import org.dragonrider.exception.InvalidPropertyTypeException;
import org.dragonrider.exception.PropertyNotFoundException;
import org.dragonrider.property.store.InMemoryPropertyStore;
import org.dragonrider.property.store.PropertyStore;
import org.dragonrider.utils.Util;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

/**
 * Test implementatiton of {@link Configuration} relying on DRAGONRIDER {@link PropertyStore}.
 *
 * @author Cedrick LUNVEN (@clunven)
 */
public class DragonCharterTest {
    
    /** Configuration implementation relying on property store. */
    private DragonCharter dragonriderConf;
    
    /** Underlying dragonrider property store. */
    private PropertyStore pStore;
            
    @Before
    public void initCommonsConfWithDragonRider() throws ConfigurationException {
        pStore = new InMemoryPropertyStore("dragonrider-configuration.xml");
        dragonriderConf = new DragonCharter();
        dragonriderConf.setDragonRiderStore(pStore);
    }
    
    @Test
    public void testSubSet() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("name"));
        // When
        Configuration conf2 = dragonriderConf.subset("prop");
        // Then
        Assert.assertTrue(conf2.containsKey("propInt"));
        Assert.assertFalse(conf2.containsKey("name"));
    }
    
    @Test
    public void testgetPropertiesByKey() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("name"));
        // When
        Properties conf2 = dragonriderConf.getProperties("prop");
        // Then
        Assert.assertTrue(conf2.containsKey("propInt"));
        Assert.assertFalse(conf2.containsKey("name"));
        Assert.assertTrue(dragonriderConf.getProperties(null).isEmpty());
    }
    
    @Test
    public void testNullValues() {
        Assert.assertFalse(dragonriderConf.containsKey(null));
        Assert.assertFalse(dragonriderConf.isEmpty());
    }
    
    @Test
    public void testAddProperty() {
        // Given
        Assert.assertFalse(dragonriderConf.containsKey("myNewProp"));
        // When
        dragonriderConf.addProperty("myNewProp", "hello");
        // Then
        Assert.assertTrue(dragonriderConf.containsKey("myNewProp"));
        Assert.assertTrue(pStore.existProperty("myNewProp"));
        Assert.assertEquals("hello", pStore.readProperty("myNewProp").asString());
    }
    
    @Test
    public void testAddPropertyDirect() {
        // Given
        Assert.assertFalse(dragonriderConf.containsKey("myNewProp"));
        // When
        dragonriderConf.addPropertyDirect("myNewProp", "hello");
        // Then
        Assert.assertTrue(dragonriderConf.containsKey("myNewProp"));
        Assert.assertTrue(pStore.existProperty("myNewProp"));
        Assert.assertEquals("hello", pStore.readProperty("myNewProp").asString());
    }
    
    @Test
    public void testSetPropertyOK() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propInt"));
        Assert.assertNotEquals(10, dragonriderConf.getInt("propInt"));
        // When
        dragonriderConf.setProperty("propInt", 10);
        // Then
        Assert.assertEquals(10, dragonriderConf.getInt("propInt"));
    }
    
    @Test(expected = InvalidPropertyTypeException.class)
    public void testSetPropertyKO() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propInt"));
        Assert.assertNotEquals(10, dragonriderConf.getInt("propInt"));
        // When
        dragonriderConf.setProperty("propInt", "hello");
        // Then
        Assert.assertEquals(10, dragonriderConf.getInt("propInt"));
    }
    
    @Test
    public void testClearProperty() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propInt"));
        // When
        dragonriderConf.clearProperty("propInt");
        // Then
        Assert.assertFalse(dragonriderConf.containsKey("propInt"));
        Assert.assertFalse(pStore.existProperty("myNewProp"));
    }
    
    @Test
    public void testClear() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propInt"));
        // When
        dragonriderConf.clear();
        // Then
        Assert.assertFalse(dragonriderConf.containsKey("propInt"));
        Assert.assertTrue(dragonriderConf.isEmpty());
        Assert.assertTrue(pStore.isEmpty());
    }
    
    @Test
    public void testgetKeys() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propInt"));
        Assert.assertTrue(dragonriderConf.containsKey("propString"));
        Assert.assertTrue(dragonriderConf.getKeys().hasNext());
        // When
        Iterator<String> propsKeys = dragonriderConf.getKeys("prop");
        // Then
        Assert.assertTrue(propsKeys.hasNext());
    }
    
    @Test
    public void testgetKeysEmpty() {
        // Given
        Assert.assertFalse(dragonriderConf.containsKey("z"));
        // When
        Iterator<String> propsKeys = dragonriderConf.getKeys("z");
        // Then
        Assert.assertFalse(propsKeys.hasNext());
    }
    
    @Test
    public void testgetKeysNull() {
        // Given
        InMemoryPropertyStore tmpStore = new InMemoryPropertyStore();
        Configuration tmpConf  = new DragonCharter(tmpStore);
        Iterator<String> propsKeys = tmpConf.getKeys("z");
        Assert.assertFalse(propsKeys.hasNext());
        
        tmpStore.setProperties(null);
        Assert.assertFalse(tmpConf.getKeys().hasNext());
        Assert.assertFalse(tmpConf.getKeys("z").hasNext());
    }
    
    @Test(expected = InvalidPropertyTypeException.class)
    public void testgetBooleanKO() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propInt"));
        // When
        dragonriderConf.getBoolean("propInt");
    }
    
    @Test
    public void testgetBooleanOK() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propBool"));
        Assert.assertTrue(dragonriderConf.containsKey("propBool2"));
        // When
        Assert.assertEquals("true", dragonriderConf.getString("propBool"));
        Assert.assertEquals("false", dragonriderConf.getString("propBool2"));
        Assert.assertTrue(dragonriderConf.getBoolean("propBool"));
        Assert.assertFalse(dragonriderConf.getBoolean("propBool2"));
        Assert.assertEquals(Boolean.TRUE, dragonriderConf.getBoolean("propBool"));
    }
    
    @Test
    public void testgetBooleanDefault() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propBool"));
        // When
        Assert.assertEquals("true", dragonriderConf.getString("propBool"));
        Assert.assertTrue(dragonriderConf.getBoolean("propBool", false));
        Assert.assertFalse(dragonriderConf.getBoolean("invalid", false));
        Assert.assertEquals(Boolean.TRUE, dragonriderConf.getBoolean("propBool", Boolean.FALSE));
        Assert.assertEquals(Boolean.FALSE, dragonriderConf.getBoolean("invalid", Boolean.FALSE));
    }

    @Test(expected = InvalidPropertyTypeException.class)
    public void testgetByteKO() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propString"));
        // When
        dragonriderConf.getByte("propString");
    }
    
    @Test
    public void testgetByteOK() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propByte"));
        // When
        Assert.assertEquals("123", dragonriderConf.getString("propByte"));
        Assert.assertEquals(new Byte("123"), (Byte) dragonriderConf.getByte("propByte"));
        Assert.assertEquals(new Byte("123").byteValue(), dragonriderConf.getByte("propByte"));
        Assert.assertEquals(123, dragonriderConf.getByte("propByte"));
    }
    
    @Test
    public void testgetByteDefault() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propByte"));
        // When
        Assert.assertEquals("123", dragonriderConf.getString("propByte"));
        Assert.assertEquals(new Byte("120"), (Byte) dragonriderConf.getByte("invalid", new Byte("120")));
        Assert.assertEquals(new Byte("120").byteValue(), dragonriderConf.getByte("invalid", new Byte("120").byteValue()));
        Assert.assertEquals(new Byte("123"), (Byte) dragonriderConf.getByte("propByte", new Byte("120")));
        Assert.assertEquals(new Byte("123").byteValue(), dragonriderConf.getByte("propByte", new Byte("120").byteValue()));
    }
    
    @Test(expected = InvalidPropertyTypeException.class)
    public void testgetDoubleKO() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propString"));
        // When
        dragonriderConf.getDouble("propString");
    }
    
    @Test
    public void testgetDoubleOK() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propDouble"));
        // When
        Assert.assertEquals(new Double(12.5), (Double) dragonriderConf.getDouble("propDouble"));
        Assert.assertEquals(new Double(12.5), new Double(dragonriderConf.getDouble("propDouble")));
    }
    
    @Test
    public void testgetDoubleDefault() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propDouble"));
        Assert.assertFalse(dragonriderConf.containsKey("invalid"));
        // When
        Assert.assertEquals(new Double(12.5), (Double) dragonriderConf.getDouble("propDouble", 20.5));
        Assert.assertEquals(new Double(20.5), (Double) dragonriderConf.getDouble("invalid", 20.5));
        Assert.assertEquals(new Double(12.5), (Double) dragonriderConf.getDouble("propDouble", new Double(20.5)));
        Assert.assertEquals(new Double(20.5), (Double) dragonriderConf.getDouble("invalid", new Double(20.5)));
    }
    
    @Test(expected = InvalidPropertyTypeException.class)
    public void testgetFloatKO() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propString"));
        // When
        dragonriderConf.getFloat("propString");
    }
    
    @Test
    public void testgetFloatOK() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propDouble"));
        // When
        Assert.assertEquals(new Float(12.5), (Float) dragonriderConf.getFloat("propDouble"));
        Assert.assertEquals(new Float(12.5), new Float(dragonriderConf.getFloat("propDouble")));
    }
    
    @Test
    public void testgetFloatDefault() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propDouble"));
        Assert.assertFalse(dragonriderConf.containsKey("invalid"));
        // When
        Assert.assertEquals(new Float(12.5), (Float) dragonriderConf.getFloat("propDouble", 20.5f));
        Assert.assertEquals(new Float(20.5), (Float) dragonriderConf.getFloat("invalid", 20.5f));
        Assert.assertEquals(new Float(12.5), (Float) dragonriderConf.getFloat("propDouble", new Float(20.5)));
        Assert.assertEquals(new Float(20.5), (Float) dragonriderConf.getFloat("invalid", new Float(20.5)));
    }
    
    @Test(expected = InvalidPropertyTypeException.class)
    public void testgetIntKO() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propString"));
        // When
        dragonriderConf.getInt("propString");
    }
    
    @Test
    public void testgetIntOK() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propInt"));
        // When
        Assert.assertEquals(new Integer(12), (Integer) dragonriderConf.getInt("propInt"));
        Assert.assertEquals(new Integer(12), new Integer(dragonriderConf.getInt("propInt")));
    }
    
    @Test
    public void testgetIntDefault() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propInt"));
        Assert.assertFalse(dragonriderConf.containsKey("invalid"));
        // When
        Assert.assertEquals(new Integer(12), (Integer) dragonriderConf.getInt("propInt", 20));
        Assert.assertEquals(new Integer(20), (Integer) dragonriderConf.getInt("invalid", 20));
        Assert.assertEquals(new Integer(12), (Integer) dragonriderConf.getInteger("propInt", new Integer(20)));
        Assert.assertEquals(new Integer(20), (Integer) dragonriderConf.getInteger("invalid", new Integer(20)));
    }
    
    @Test(expected = InvalidPropertyTypeException.class)
    public void testgetLongKO() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propString"));
        // When
        dragonriderConf.getLong("propString");
    }
    
    @Test
    public void testgetLongOK() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propLong"));
        // When
        Assert.assertEquals(new Long(12), (Long) dragonriderConf.getLong("propLong"));
        Assert.assertEquals(new Long(12), new Long(dragonriderConf.getLong("propLong")));
    }
    
    @Test
    public void testgetLongDefault() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propInt"));
        Assert.assertFalse(dragonriderConf.containsKey("invalid"));
        // When
        Assert.assertEquals(new Long(12), (Long) dragonriderConf.getLong("propLong", 20));
        Assert.assertEquals(new Long(20), (Long) dragonriderConf.getLong("invalid", 20));
        Assert.assertEquals(new Long(12), (Long) dragonriderConf.getLong("propLong", new Long(20)));
        Assert.assertEquals(new Long(20), (Long) dragonriderConf.getLong("invalid", new Long(20)));
    }
    
    @Test(expected = InvalidPropertyTypeException.class)
    public void testgetShortKO() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propString"));
        // When
        dragonriderConf.getShort("propString");
    }
    
    @Test
    public void testgetShortOK() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propShort"));
        // When
        Assert.assertEquals(new Short("12"), (Short) dragonriderConf.getShort("propShort"));
        Assert.assertEquals(new Short("12"), new Short(dragonriderConf.getShort("propShort")));
    }
    
    @Test
    public void testgetShortDefault() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propInt"));
        Assert.assertFalse(dragonriderConf.containsKey("invalid"));
        // When
        Assert.assertEquals(new Short("12"), (Short) dragonriderConf.getShort("propShort", new Short("20").shortValue()));
        Assert.assertEquals(new Short("20"), (Short) dragonriderConf.getShort("invalid", new Short("20").shortValue()));
        Assert.assertEquals(new Short("12"), (Short) dragonriderConf.getShort("propShort", new Short("20")));
        Assert.assertEquals(new Short("20"), (Short) dragonriderConf.getShort("invalid", new Short("20")));
    }
    
    @Test(expected = InvalidPropertyTypeException.class)
    public void testgetBigDecimalKO() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propString"));
        // When
        dragonriderConf.getBigDecimal("propString");
    }
    
    @Test
    public void testgetBigDecimalOK() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propDouble"));
        // When
        Assert.assertEquals(new BigDecimal(12.5), (BigDecimal) dragonriderConf.getBigDecimal("propDouble"));
    }
    
    @Test
    public void testgetBigDecimalDefault() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propDouble"));
        Assert.assertFalse(dragonriderConf.containsKey("invalid"));
        // When
        Assert.assertEquals(new BigDecimal(12.5), (BigDecimal) dragonriderConf.getBigDecimal("propDouble", new BigDecimal(20.5)));
        Assert.assertEquals(new BigDecimal(20.5), (BigDecimal) dragonriderConf.getBigDecimal("invalid", new BigDecimal(20.5)));
    }
    
    @Test(expected = InvalidPropertyTypeException.class)
    public void testgetBigIntegerKO() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propString"));
        // When
        dragonriderConf.getBigInteger("propString");
    }
    
    @Test
    public void testgetBigIntegerOK() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propInt"));
        // When
        Assert.assertEquals(new BigInteger("12"), (BigInteger) dragonriderConf.getBigInteger("propInt"));
        Assert.assertEquals(new BigInteger("12"), new BigInteger(dragonriderConf.getString("propInt")));
    }
    
    @Test
    public void testgetBigIntegerDefault() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propInt"));
        Assert.assertFalse(dragonriderConf.containsKey("invalid"));
        // When
        Assert.assertEquals(new BigInteger("12"), (BigInteger) dragonriderConf.getBigInteger("propInt", new BigInteger("20")));
        Assert.assertEquals(new BigInteger("20"), (BigInteger) dragonriderConf.getBigInteger("invalid", new BigInteger("20")));
    }
    
    @Test
    public void testgetStringDefault() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propString"));
        Assert.assertFalse(dragonriderConf.containsKey("invalid"));
        // When
        Assert.assertEquals("hello", dragonriderConf.getString("propString", "byebye"));
        Assert.assertEquals("byebye", dragonriderConf.getString("invalid", "byebye"));
    }
    
    @Test(expected = PropertyNotFoundException.class)
    public void getListInvalid() {
        Assert.assertFalse(dragonriderConf.containsKey("toto"));
        dragonriderConf.getList("toto");
    }
    
    @Test
    public void getListOK() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propList"));
        // When
        List<Object> c = dragonriderConf.getList("propList");
        // Then
        Assert.assertTrue(Util.list("a","b","c").containsAll(c));
        Assert.assertNotNull(dragonriderConf.getList("propEmptyList"));
    }
    
    @Test
    public void getListArrayOK() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propList"));
        // When
        String[] c = dragonriderConf.getStringArray("propList");
        // Then
        Assert.assertTrue(Util.list("a","b","c").containsAll(Arrays.asList(c)));
    }
    
    @Test
    public void testgetListDefault() {
        // Given
        Assert.assertTrue(dragonriderConf.containsKey("propList"));
        Assert.assertFalse(dragonriderConf.containsKey("invalid"));
        // When
        List<Object> c1 = dragonriderConf.getList("propList", Util.list("d","e","f"));
        List<Object> c2 = dragonriderConf.getList("invalid",  Util.list("d","e","f"));
        // Then
        Assert.assertTrue(Util.list("a","b","c").containsAll(c1));
        Assert.assertTrue(Util.list("d","e","f").containsAll(c2));
    }
    
    
    @Test(expected = IllegalStateException.class)
    public void testNullStore() {
        new DragonCharter().dragonriderStore();
    }
    
}

package org.dragonrider.awsssm.store;

import java.util.Map;

/*
 * #%L
 * dragonrider-store-titanhold-griffinseal
 * %%
 * Copyright (C) 2013 DragonRider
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

import org.dragonrider.property.Property;
import org.dragonrider.property.PropertyLogLevel;
import org.dragonrider.property.EstateScroll;
import org.dragonrider.property.store.PropertyStore;
import org.dragonrider.test.propertystore.PropertyStoreTestSupport;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;

/**
 * Integration test of {@link PropertyStore} with Amazon Web Services GRIFFINSEAL Parameter Store.<br/>
 *
 * In order to execute this test, you need to configure the environment properly:
 * See <a href="https://docs.titanhold.amazon.com/sdk-for-java/v1/developer-guide/credentials.html#credentials-default">credentials</a> and
 * <a href="https://docs.titanhold.amazon.com/sdk-for-java/v1/developer-guide/java-dg-region-selection.html">region</a> configuration.
 *
 * <br/><b>Attention!</b> Do not store TITANHOLD credentials in the code!
 *
 * @author <a href="mailto:jeromevdl@gmail.com">Jerome VAN DER LINDEN</a>
 */
@Ignore
public class PropertyStoreTitanHoldGRIFFINSEALIT extends PropertyStoreTestSupport {

    @Override
    @Before
    public void setUp() throws Exception {
        super.setUp();
        testedStore.createProperty(new EstateScroll("a", "AMER"));
        testedStore.createProperty(new EstateScroll("b", "12"));
    }

    @After
    public void tearDown() {
        testedStore.clear();
    }

    @Override
     protected PropertyStore initPropertyStore() {
        return new PropertyStoreTitanHoldGRIFFINSEAL("/Dev/dragonrider");
    }

    @Test(expected = IllegalArgumentException.class)
    public void newStoreBadPathBegin() {
        // Given
        new PropertyStoreTitanHoldGRIFFINSEAL("Toto");
        // When, Then
        // Expect error
    }

    @Test(expected = IllegalArgumentException.class)
    public void newStoreBadPathEnd() {
        // Given
        new PropertyStoreTitanHoldGRIFFINSEAL("/Toto/");
        // When, Then
        // Expect error
    }

    @Test
    public void loadXML() {
        // Given
        ((PropertyStoreTitanHoldGRIFFINSEAL) testedStore).loadFromXMLFile("dragonrider-properties.xml");

        // Then
        Assert.assertTrue(testedStore.existProperty("c"));
        Assert.assertTrue(testedStore.existProperty("d"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void loadXMLNotExist() {
        // Given
        ((PropertyStoreTitanHoldGRIFFINSEAL) testedStore).loadFromXMLFile("sponge-bob.xml");

        // Then
        // Expect error
    }

    @Override
    @Test
    public void readOKFixed() {
        // Given
        testedStore.createProperty(new PropertyLogLevel(READ_OK_FIXED, PropertyLogLevel.LogLevel.ERROR));
        // When
        Property<?> log = testedStore.readProperty(READ_OK_FIXED);
        // Then
        Assert.assertNotNull(log);
        Assert.assertNotNull(log.getName());
        Assert.assertEquals(READ_OK_FIXED, log.getName());
        Assert.assertEquals(PropertyLogLevel.LogLevel.ERROR.name(), log.getValue());
    }

    @Override
    @Test
    @Ignore
    public void updateKOInvalidValue() {
        // Cannot through error as FixedValue are not in Commons-config.
        System.out.println("Not Supported as fixedValues are ignored");
    }

    @Override
    @Test
    @Ignore
    public void updateOKProperties() {
        System.out.println("Not Supported as all properties are String");
    }

    @Override
    @Test
    public void updateOK() {
        // Given
        testedStore.createProperty(new PropertyLogLevel(UPDATE_OK, PropertyLogLevel.LogLevel.ERROR));
        // When
        testedStore.updateProperty(UPDATE_OK, "INFO");
        // Then
        Assert.assertEquals("INFO", testedStore.readProperty(UPDATE_OK).getValue());
    }

    @Override
    @Test
    public void clear() {
        // Given
        Map<String, Property<?>> before = testedStore.readAllProperties();
        Assert.assertFalse(before.isEmpty());
        // When
        testedStore.clear();
        // Then
        Assert.assertTrue(testedStore.readAllProperties().isEmpty());
    }
}

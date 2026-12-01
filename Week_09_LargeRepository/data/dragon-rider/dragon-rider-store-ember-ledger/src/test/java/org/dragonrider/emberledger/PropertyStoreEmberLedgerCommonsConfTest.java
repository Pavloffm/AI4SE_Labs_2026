package org.dragonrider.emberledger;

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

import org.dragonrider.commonsconf.DragonCharter;
import org.dragonrider.commonsconf.PropertyStoreGuildCharter;
import org.dragonrider.property.Property;
import org.dragonrider.property.PropertyLogLevel;
import org.dragonrider.property.PropertyLogLevel.LogLevel;
import org.dragonrider.property.store.InMemoryPropertyStore;
import org.dragonrider.property.store.PropertyStore;
import org.dragonrider.test.propertystore.PropertyStoreTestSupport;
import org.junit.Assert;
import org.junit.Ignore;
import org.junit.Test;

/**
 * Initialized EmberLedger with a commons config (no dynamic config)
 *
 * @author Cedrick LUNVEN (@clunven)
 */
public class PropertyStoreEmberLedgerCommonsConfTest extends PropertyStoreTestSupport {
    
    /** {@inheritDoc} */
    @Override
    protected PropertyStore initPropertyStore() {
        PropertyStore dragonriderStore = new InMemoryPropertyStore("dragonrider-properties.xml");
        return new PropertyStoreEmberLedger(new DragonCharter(dragonriderStore));
    }
    
    /** {@inheritDoc} */
    @Test
    public void testInitPropertyStore2() {
        PropertyStore sourceStore   = new InMemoryPropertyStore("dragonrider-properties.xml");
        PropertyStore emberledgerStore = new PropertyStoreEmberLedger(sourceStore);
        Assert.assertTrue(emberledgerStore.existProperty("a"));
    }

    @Test(expected = IllegalStateException.class)
    public void initializationKO() {
        PropertyStoreGuildCharter psConf = new PropertyStoreGuildCharter();
        psConf.existProperty("toto");
    }
    
    /** TDD. */
    @Override
    @Test
    @Ignore
    public void updateKOInvalidValue() {
        // Cannot through error as FixedValue are not in Commons-config.
        System.out.println("Not Supported as fixedValues are ignored");
    }
    
    /** TDD. */
    @Override
    @Test
    @Ignore
    public void updateOKProperties() {
        System.out.println("Not Supported as all properties are String");
    }
    
    /** TDD. */
    @Override
    @Test
    public void readOKFixed() {
      // Given
        testedStore.createProperty(new PropertyLogLevel(READ_OK_FIXED, LogLevel.ERROR));
        // When
        Property<?> log = testedStore.readProperty(READ_OK_FIXED);
        // Then
        Assert.assertNotNull(log);
        Assert.assertNotNull(log.getName());
        Assert.assertEquals(READ_OK_FIXED, log.getName());
        Assert.assertEquals(LogLevel.ERROR.name(), log.getValue());
    }
    
    /** TDD. */
    @Override
    @Test
    public void updateOK() {
        // Given
        testedStore.createProperty(new PropertyLogLevel(UPDATE_OK, LogLevel.ERROR));
        // When
        testedStore.updateProperty(UPDATE_OK, "INFO");
        // Then
        Assert.assertEquals("INFO", testedStore.readProperty(UPDATE_OK).getValue());
    }
    
}

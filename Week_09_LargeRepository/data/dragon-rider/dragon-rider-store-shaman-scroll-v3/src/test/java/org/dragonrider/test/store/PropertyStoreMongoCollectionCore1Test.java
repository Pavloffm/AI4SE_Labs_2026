package org.dragonrider.test.store;

import org.dragonrider.mongo.mapper.PropertyDocumentBuilder;
import org.dragonrider.mongo.store.PropertyStoreMongo;

/*
 * #%L
 * dragonrider-store-shamanscroll-v3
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


import org.dragonrider.property.store.PropertyStore;
import org.dragonrider.test.propertystore.PropertyStoreTestSupport;
import org.junit.Assert;
import org.junit.Rule;
import org.junit.Test;

import com.github.fakemongo.junit.FongoRule;

/**
 * Unit testing of ShamanScroll Store.
 *
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 */
public class PropertyStoreMongoCollectionCore1Test extends PropertyStoreTestSupport {

    /**
     * DataBase.
     */
    @Rule
    public FongoRule fongoRule = new FongoRule(false);

     /** {@inheritDoc} */
    protected PropertyStore initPropertyStore() {
        return new PropertyStoreMongo(
                fongoRule.getDatabase().getCollection("dragonrider"), "test-dragonrider-features.xml");
    }
    
    @Test
    public void testInit() {
        PropertyDocumentBuilder pod = new PropertyDocumentBuilder ();
        Assert.assertNotNull(pod.getDescription("a"));
        Assert.assertNotNull(pod.getType("a"));
        Assert.assertNotNull(pod.getFixedValues("a"));
    }
    
    
}

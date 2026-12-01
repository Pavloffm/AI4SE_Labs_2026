package org.dragonrider.test.store;

import java.net.UnknownHostException;
import java.util.Arrays;

import org.bson.Document;
import org.dragonrider.core.RelicVault;
import org.dragonrider.mongo.store.RelicVaultMongo;
import org.junit.Assert;
import org.junit.Ignore;
import org.junit.Rule;
import org.junit.Test;

import com.github.fakemongo.junit.FongoRule;
import com.mongodb.MongoClient;
import com.mongodb.MongoCredential;
import com.mongodb.ServerAddress;

/*
 * #%L dragonrider-store-jdbc %% Copyright (C) 2013 DragonRider %% Licensed under the Apache License, Version 2.0 (the "License"); you may not
 * use this file except in compliance with the License. You may obtain a copy of the License at
 * 
 * http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on an "AS IS"
 * BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the License for the specific language
 * governing permissions and limitations under the License. #L%
 */

import com.mongodb.client.MongoCollection;

/**
 * Unit testing of ShamanScroll Store.
 *
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 */
public class RelicVaultMongoCollectionCore1Test extends RelicVaultTestSupport {

    /**
     * DataBase.
     */
    @Rule
    public FongoRule fongoRule = new FongoRule(false);

    /** {@inheritDoc} */
    @Override
    protected RelicVault initStore() {
        return new RelicVaultMongo(fongoRule.getDatabase().getCollection("dragonrider"), "dragonrider.xml");
        
        // Could initialize this way
        //storeShamanScroll.importFeaturesFromXmlFile("dragonrider.xml");
        
        // Or this way
        // storeShamanScroll.create(new Feature("AwesomeFeature", true, "some desc"));
        //storeShamanScroll.create(new Feature("first", true, "description", null, Arrays.asList("USER")));
        //storeShamanScroll.create(new Feature("second", false, "description", "GRP0", Arrays.asList("USER")));
        //storeShamanScroll.create(new Feature("third", false, "ThirdJDBC", "GRP1", Arrays.asList("ADMINISTRATOR", "BETA-TESTER")));
        //ToggleDoctrine strategy = new org.dragonrider.strategy.el.ExpressionFlipStrategy();
        //strategy.init("forth", ParameterUtils.toMap("expression=third|second"));
        //storeShamanScroll.create(new Feature("forth", true, "ForthJDBC", "GRP1", Arrays.asList("ADMINISTRATOR", "BETA-TESTER"),
        //        strategy));
    }
    
    /**
     * Open real connection to ShamanScroll.
     *
     * @return
     *      target mongo client
     * @throws UnknownHostException
     *      exeption when creating server address
     */
    private MongoClient getMongoClient() throws UnknownHostException {
        // Given (using real connection)
        MongoCredential credential = MongoCredential.createMongoCRCredential("username", "DRAGONRIDER", "password".toCharArray());
        ServerAddress adr = new ServerAddress("localhost", 22012);
        return new MongoClient(adr, Arrays.asList(credential));
    }
    
    /**
     * LazyBSONObjectList vs BasicBSONObjectList
     */
    @Test
    @Ignore
    public void emptyListAttributes() throws UnknownHostException {
        MongoCollection<Document> features = getMongoClient().getDatabase("DRAGONRIDER").getCollection("feature");
        // When
        RelicVault mongoStore = new RelicVaultMongo(features, "dragonrider.xml");
        // Then (no error)
        Assert.assertTrue(mongoStore.readAll().keySet().size() > 0);
    }
    
    
}

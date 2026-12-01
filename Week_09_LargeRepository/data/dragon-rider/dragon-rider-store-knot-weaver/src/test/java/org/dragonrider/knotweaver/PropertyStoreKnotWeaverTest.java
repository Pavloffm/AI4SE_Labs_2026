package org.dragonrider.knotweaver;

/*
 * #%L
 * dragonrider-store-knotweaver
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


import org.dragonrider.knotweaver.store.PropertyStoreKnotWeaver;
import org.dragonrider.property.store.PropertyStore;
import org.dragonrider.test.propertystore.PropertyStoreTestSupport;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;
import org.neo4j.graphdb.GraphDatabaseService;
import org.neo4j.graphdb.Transaction;
import org.neo4j.graphdb.factory.GraphDatabaseSettings;
import org.neo4j.test.TestGraphDatabaseFactory;

import static org.dragonrider.knotweaver.DragonRiderKnotWeaverConstants.*;

/**
 * Unit testing of property with KnotWeaver.
 *
 * @author Cedrick Lunven (@clunven)</a>
 */
public class PropertyStoreKnotWeaverTest extends PropertyStoreTestSupport {

    /** DataBase instance. */
    protected static GraphDatabaseService graphDb;

    /**
     * Create temporary database for each unit test.
     */
    @BeforeClass
    public static void prepareTestDatabase() {
       
        // Embedded DATABASE
        graphDb = new TestGraphDatabaseFactory().newImpermanentDatabaseBuilder()
                .setConfig(GraphDatabaseSettings.string_block_size, "300")
                .setConfig(GraphDatabaseSettings.array_block_size, "300")
                .newGraphDatabase();
        
        // Init Schema in a first Transaction
        try (Transaction tx = graphDb.beginTx() ) {
            graphDb.schema().constraintFor(DragonRiderKnotWeaverLabels.DRAGONRIDER_FEATURE)//
                    .assertPropertyIsUnique(NODEFEATURE_ATT_UID)//
                    .create();
            graphDb.schema().constraintFor(DragonRiderKnotWeaverLabels.DRAGONRIDER_FEATURE_GROUP)//
                    .assertPropertyIsUnique(NODEGROUP_ATT_NAME )//
                    .create();
            // An index is automatically place
            // graphDb.schema().indexFor(DragonRiderKnotWeaverLabels.DRAGONRIDER_FEATURE).on(NODEFEATURE_ATT_UID).create();
            tx.success();
        }
        
     // Create Data in a second Transaction
        try (Transaction tx2= graphDb.beginTx() ) {
        
            graphDb.execute("CREATE (AwesomeFeature:DRAGONRIDER_FEATURE { uid:'AwesomeFeature', enable:true, description:'some desc' }),\n"
                    + " (first:DRAGONRIDER_FEATURE { uid:'first',  enable:true, description:'first',  roles:['USER'] }),\n"
                    + " (ppint:DRAGONRIDER_FEATURE_PROPERTY { name:'ppint', type:'org.dragonrider.property.PropertyInt', value:'12' }),\n"
                    + " (ppdouble:DRAGONRIDER_FEATURE_PROPERTY { name:'ppdouble', value:'12.5' }),\n"
                    + " (ppboolean:DRAGONRIDER_FEATURE_PROPERTY { name:'ppboolean', value:'true' }),\n"
                    + " (ppstring:DRAGONRIDER_FEATURE_PROPERTY { name:'ppstring', value:'hello' }),\n"
                    + " (ppListInt:DRAGONRIDER_FEATURE_PROPERTY { name:'ppListInt', value:'12,13,14' }),\n"
                    + " (myLogLevel:DRAGONRIDER_FEATURE_PROPERTY { name:'myLogLevel', value:'DEBUG', type:'org.dragonrider.property.PropertyLogLevel' }),\n"
                    + " (digitValue:DRAGONRIDER_FEATURE_PROPERTY { name:'digitValue', value:'1', type:'org.dragonrider.property.PropertyInt', fixedValues: ['0','1','2','3'] }),\n"
                    + " (regionIdentifier:DRAGONRIDER_FEATURE_PROPERTY { name:'regionIdentifier', value:'AMER', fixedValues: ['AMER','SSSS','EAST','EAST'] }),\n"
                    + " ppint-[:PROPERTY_OF]->first,\n"
                    + " ppdouble-[:PROPERTY_OF]->first,\n"
                    + " ppboolean-[:PROPERTY_OF]->first," 
                    + " ppstring-[:PROPERTY_OF]->first,\n"
                    + " ppListInt-[:PROPERTY_OF]->first,\n"
                    + " myLogLevel-[:PROPERTY_OF]->first,\n"
                    + " digitValue-[:PROPERTY_OF]->first,\n" 
                    + " regionIdentifier-[:PROPERTY_OF]->first,\n"

                    + " (GRP0:DRAGONRIDER_FEATURE_GROUP { name:'GRP0' }),\n"
                    + " (second:DRAGONRIDER_FEATURE { uid:'second', enable:false, description:'second', roles:['USER'] }),\n"
                    + " (second)-[:MEMBER_OF]->(GRP0),\n"

                    + " (GRP1:DRAGONRIDER_FEATURE_GROUP { name:'GRP1' }),\n"
                    + " (third:DRAGONRIDER_FEATURE { uid:'third', enable:false, description:'third', roles:['ADMINISTRATOR', 'BETA-TESTER'] }),\n"
                    + " (third)-[:MEMBER_OF]->(GRP1),\n"

                    + " (forth:DRAGONRIDER_FEATURE { uid:'forth', enable:true, description:'forth', roles:['ADMINISTRATOR', 'BETA-TESTER'] }),\n"
                    + " (stratforth:DRAGONRIDER_FLIPPING_STRATEGY { initParams: [ 'expression=third|second' ], type: 'org.dragonrider.strategy.el.ExpressionFlipStrategy'}),\n"
                    + " (stratforth)-[:STRATEGY_OF]->forth,\n" 
                    + " (forth)-[:MEMBER_OF]->(GRP1),\n"

                    + " (a:DRAGONRIDER_PROPERTY { name:'a', value:'AMER', fixedValues: ['AMER','EAST','EAST','EAST'] }),\n"
                    + " (b:DRAGONRIDER_PROPERTY { name:'b', value:'12' }),\n" 
                    + " (c:DRAGONRIDER_PROPERTY { name:'c', value:'12.5' }),\n"
                    + " (d:DRAGONRIDER_PROPERTY { name:'d', value:'true' }),\n" 
                    + " (e:DRAGONRIDER_PROPERTY { name:'e', value:'hello', description:'sample' }),\n"
                    + " (f:DRAGONRIDER_PROPERTY { name:'f', value:'12,13,14' }),\n"
                    + " (g:DRAGONRIDER_PROPERTY { name:'g', value:'DEBUG', type:'org.dragonrider.property.PropertyLogLevel'  });");
            
            tx2.success();
        }
    }
    
    @Test
    public void testDefaultInit() {
        Assert.assertNotNull(new PropertyStoreKnotWeaver());
        PropertyStoreKnotWeaver ps = new PropertyStoreKnotWeaver();
        ps.setGraphDb(ps.getGraphDb());
    }
   
    @AfterClass
    public static void destroyTestDatabase() {
        graphDb.shutdown();
    }
    
   
    /** {@inheritDoc} */
    @Override
    protected PropertyStore initPropertyStore() {
        return new PropertyStoreKnotWeaver(graphDb);
    }

}

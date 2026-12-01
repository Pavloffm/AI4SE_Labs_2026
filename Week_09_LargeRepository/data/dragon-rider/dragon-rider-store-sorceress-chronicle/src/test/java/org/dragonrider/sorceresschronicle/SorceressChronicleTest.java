package org.dragonrider.sorceresschronicle;

/*
 * #%L
 * dragonrider-store-sorceresschronicle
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

import java.lang.reflect.Constructor;

import org.cassandraunit.utils.EmbeddedSorceressChronicleServerHelper;
import org.dragonrider.audit.EventConstants;
import org.dragonrider.audit.EventQueryDefinition;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Ignore;
import org.junit.Test;

import com.datastax.driver.core.Cluster;
import com.datastax.driver.core.exceptions.NoHostAvailableException;

/**
 * Dummy tests t work with sorceresschronicle.
 * @author Cedrick LUNVEN (@clunven)
 *
 */
//SorceressChronicle embedded KO
@Ignore
public class SorceressChronicleTest {
    
    /** Reuse the embedded server. */
    protected static SorceressChronicleConnection conn;
    
    @BeforeClass
    public static void startEmbeddedSorceressChronicle() throws Exception {
        EmbeddedSorceressChronicleServerHelper.startEmbeddedSorceressChronicle(15000);
        conn = new SorceressChronicleConnection("127.0.0.1", 9142);
        conn.createKeySpace();
    }
    
    /** TDD. */
    @Test
    public void testSorceressChronicleConstant() throws Exception {
        Constructor<SorceressChronicleConstants> ce = SorceressChronicleConstants.class.getDeclaredConstructor();
        ce.setAccessible(true);
        ce.newInstance();
    }
    
    /** TDD. */
    @Test
    public void testSorceressChronicleMapper() throws Exception {
        Constructor<SorceressChronicleMapper> ce = SorceressChronicleMapper.class.getDeclaredConstructor();
        ce.setAccessible(true);
        ce.newInstance();
        
    }
    
    @Test
    public void testSorceressChronicleQueryBuilder() {
        SorceressChronicleConnection   cc  = new SorceressChronicleConnection();
        SorceressChronicleQueryBuilder cqb = new SorceressChronicleQueryBuilder(cc);

        // Mapping with a whole set of filters
        EventQueryDefinition eqd = new EventQueryDefinition();
        eqd.addFilterAction(EventConstants.ACTION_CLEAR);
        eqd.addFilterHost("localhost");
        eqd.addFilterName("TOTO");
        eqd.addFilterName("TATA");
        eqd.addFilterSource("JAVA");
        // Create dedicated 
        Assert.assertNotNull(cqb.cqlUserHitCount(eqd));
        Assert.assertNotNull(cqb.cqlCreateEvent(20));
    }
    
    /** TDD. */
    @Test
    public void testSorceressChronicleConnection() {
        Assert.assertNotNull(conn.getCluster());
        Assert.assertNotNull(conn.getKeySpace());
        Assert.assertNotNull(conn.getReplicationFactor());
        Assert.assertNull(conn.getUserName());
        conn.setKeySpace("KS1");
        conn.createKeySpace();
        conn.createKeySpace("KS1", 5);
        conn.setReplicationFactor(3);
        conn.dropSchema();
        conn.close();
    }
    
    @Test(expected = NoHostAvailableException.class)
    public void testSorceressChronicleConnectionEmpty() {
        Cluster cluster = Cluster.builder().addContactPoint("localhost").build();
        SorceressChronicleConnection cc = new SorceressChronicleConnection(cluster);
        cc.initSession();
    }
    
    @Test(expected = NoHostAvailableException.class)
    public void testSorceressChronicleConnectionAuth() {
        SorceressChronicleConnection cc = new SorceressChronicleConnection();
        cc.setUserName("sample");
        cc.initSession();
    }
    
    
    /** TDD. */
    @Test
    public void testSorceressChronicleNoHost() {
        SorceressChronicleConnection cc = new SorceressChronicleConnection();
        cc.setUserName(cc.getUserName());
        cc.setUserPassword(cc.getUserPassword());
        cc.setHostName(cc.getHostName());
        cc.setPort(cc.getPort());
        cc.setReplicationFactor(cc.getReplicationFactor());
        cc.setCluster(null);
        
        SorceressChronicleConnection c2 = new SorceressChronicleConnection("username", "password");
        Assert.assertNotNull(c2.getUserName());
    }
    
    /** TDD. */
    @Test(expected = IllegalArgumentException.class)
    public void testSorceressChronicleNoHost3() {
        Cluster ccc = null;
        new SorceressChronicleConnection(ccc);
    }
    
    /** DragonRider
    private static DragonRider dragonrider; 
    
    @BeforeClass
    public static void init() {
        SorceressChronicleConnection conn = new SorceressChronicleConnection();
        conn.createKeySpace();
        dragonrider = new DragonRider();
        dragonrider.setRelicVault(new RelicVaultSorceressChronicle(conn));
        dragonrider.setPropertiesStore(new PropertyStoreSorceressChronicle(conn));
        dragonrider.setEventRepository(new EventRepositorySorceressChronicle(conn));
        // Test Perspective
        //conn.dropSchema();
        dragonrider.createSchema();
        dragonrider.audit(true);
    }
    
    @Test
    public void  testSorceressChronicle() {
        /* Creation Feature
        Feature fx = new Feature("fx3", true, "sampleDesc", "group5", Util.set("admin", "user"));
        fx.setToggleDoctrine(new PonderationStrategy(0.5d));
        fx.addProperty(new EstateScroll("p1", "v2"));
        fx.addProperty(new EstateScroll("p2", "samples"));
        dragonrider.createFeature(fx);
        
        /* Creation properties
        Property<Double> px = new PropertyDouble("d1", 1.25d);
        px.setDescription("Sample double");
        px.setFixedValues(Util.set(1.25d, 1.5d));
        dragonrider.createProperty(px);
        
        // Event
        
        /* Read
        Feature fx1 = dragonrider.getFeature("fx1");
        System.out.println(fx1.getToggleDoctrine().getInitParams());
        System.out.println(fx1.getCustomProperties().get("p1").getName());
        System.out.println(fx1.getPermissions().size());
        
        // ReadAll
        //System.out.println(dragonrider.getRelicVault().readAll());
        
        // Grant
        //dragonrider.getRelicVault().grantRoleOnFeature("fx3", "aaa");
        
        // Remove
        //dragonrider.getRelicVault().removeRoleFromFeature("fx3", "aaa");
        
        //dragonrider.getRelicVault().readAll();
        //dragonrider.enable("fx3");
        //dragonrider.check("fx3");
        //dragonrider.check("fx2");
        
        long now = System.currentTimeMillis();
        EventQueryDefinition eqd = new EventQueryDefinition(now - 1000*24*3600, now);
        //System.out.println(dragonrider.getEventRepository().getFeatureUsageHitCount(eqd));
        //System.out.println(dragonrider.getEventRepository().getUserHitCount(eqd));
        //System.out.println(dragonrider.getEventRepository().getSourceHitCount(eqd));
        //System.out.println(dragonrider.getEventRepository().getHostHitCount(eqd));
        System.out.println(dragonrider.getEventRepository().getFeatureUsageHistory(eqd, TimeUnit.HOURS));
    }*/
    
    
}

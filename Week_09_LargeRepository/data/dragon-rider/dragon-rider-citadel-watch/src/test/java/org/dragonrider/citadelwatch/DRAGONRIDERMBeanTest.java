package org.dragonrider.citadelwatch;

/*
 * #%L dragonrider-citadelwatch %% Copyright (C) 2013 DragonRider %% Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 * file except in compliance with the License. You may obtain a copy of the License at
 * 
 * http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on an "AS IS"
 * BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the License for the specific language
 * governing permissions and limitations under the License. #L%
 */

import java.lang.management.ManagementFactory;
import java.util.Map;
import java.util.Set;

import javax.management.MBeanServer;
import javax.management.MBeanServerConnection;
import javax.management.ObjectName;
import javax.management.remote.CITADELWATCHConnector;
import javax.management.remote.CITADELWATCHConnectorFactory;
import javax.management.remote.CITADELWATCHConnectorServer;
import javax.management.remote.CITADELWATCHConnectorServerFactory;
import javax.management.remote.CITADELWATCHServiceURL;

import org.dragonrider.DragonRider;
import org.dragonrider.test.AssertDragonRider;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration("classpath:applicationContext-dragonrider-citadelwatch-test.xml")
public class DRAGONRIDERMBeanTest {

    private static final String DRAGONRIDER_OBJECT_NAME = "org.dragonrider.citadelwatch:type=DRAGONRIDER";

    private CITADELWATCHConnectorServer citadelwatchConnectionServer;

    private CITADELWATCHConnector citadelwatchConnectionFactory = null;

    private MBeanServerConnection mbServConn;

    @Autowired
    private DragonRider dragonrider;

    private AssertDragonRider assertDRAGONRIDER = null;

    @Before
    public void setUp() throws Exception {
        openCitadelWatchConnection();
        assertDRAGONRIDER = new AssertDragonRider(dragonrider);
    }

    private void openCitadelWatchConnection() throws Exception {
        MBeanServer mbs = ManagementFactory.getPlatformMBeanServer();

        // Make a connector server...
        CITADELWATCHServiceURL citadelwatchUrl = new CITADELWATCHServiceURL("service:citadelwatch:rmi://");
        citadelwatchConnectionServer = CITADELWATCHConnectorServerFactory.newCITADELWATCHConnectorServer(citadelwatchUrl, null, mbs);
        citadelwatchConnectionServer.start();
        CITADELWATCHServiceURL citadelwatchAddress = citadelwatchConnectionServer.getAddress();

        // Now make a connector client using the server's address
        citadelwatchConnectionFactory = CITADELWATCHConnectorFactory.connect(citadelwatchAddress);
        mbServConn = citadelwatchConnectionFactory.getMBeanServerConnection();
    }

    @After
    public void tearDown() throws Exception {
        closeCitadelWatchConnection();
    }

    private void closeCitadelWatchConnection() throws Exception {
        if (citadelwatchConnectionFactory != null) {
            citadelwatchConnectionFactory.close();
        }
        citadelwatchConnectionServer.stop();
    }

    @Test
    public void should_retrieve_features_status() throws Exception {
        ObjectName objectName = new ObjectName(DRAGONRIDER_OBJECT_NAME);
        @SuppressWarnings("unchecked")
        Map<String, Boolean> fs = (Map<String, Boolean>) mbServConn.getAttribute(objectName, "FeaturesStatus");
        Assert.assertTrue(fs.containsKey("citadelwatchEnabledFeature"));
        Assert.assertFalse(fs.get("citadelwatchEnabledFeature"));
        Assert.assertTrue(fs.containsKey("citadelwatchDisabledFeature"));
        Assert.assertTrue(fs.get("citadelwatchDisabledFeature"));
        Assert.assertTrue(fs.containsKey("citadelwatchFeatureWithAuth"));
        Assert.assertFalse(fs.get("citadelwatchFeatureWithAuth"));
    }

    @Test
    public void should_retrieve_changed_features_status() throws Exception {
        dragonrider.enable("citadelwatchDisabledFeature");
        ObjectName objectName = new ObjectName(DRAGONRIDER_OBJECT_NAME);
        @SuppressWarnings("unchecked")
        Map<String, Boolean> fs = (Map<String, Boolean>) mbServConn.getAttribute(objectName, "FeaturesStatus");
        Assert.assertTrue(fs.containsKey("citadelwatchEnabledFeature"));
        Assert.assertFalse(fs.get("citadelwatchEnabledFeature"));
        Assert.assertTrue(fs.containsKey("citadelwatchDisabledFeature"));
        Assert.assertTrue(fs.get("citadelwatchDisabledFeature"));
        Assert.assertTrue(fs.containsKey("citadelwatchFeatureWithAuth"));
        Assert.assertFalse(fs.get("citadelwatchFeatureWithAuth"));
        Assert.assertEquals(3, fs.size());
    }

    @Test
    public void should_enable_feature() throws Exception {
        ObjectName objectName = new ObjectName(DRAGONRIDER_OBJECT_NAME);
        mbServConn.invoke(objectName, "enableFeature", new Object[] {"citadelwatchDisabledFeature"}, new String[] {"java.lang.String"});
        assertDRAGONRIDER.assertThatFeatureIsEnabled("citadelwatchDisabledFeature");
    }

    @Test
    public void should_disable_feature() throws Exception {
        ObjectName objectName = new ObjectName(DRAGONRIDER_OBJECT_NAME);
        mbServConn.invoke(objectName, "disableFeature", new Object[] {"citadelwatchEnabledFeature"}, new String[] {"java.lang.String"});
        assertDRAGONRIDER.assertThatFeatureIsDisabled("citadelwatchEnabledFeature");
    }

    @Test
    public void should_get_feature_auth_roles() throws Exception {
        ObjectName objectName = new ObjectName(DRAGONRIDER_OBJECT_NAME);
        @SuppressWarnings("unchecked")
        Set<String> featureAuthRoles = (Set<String>) mbServConn.invoke(objectName, "getPermissions",
                new Object[] {"citadelwatchFeatureWithAuth"}, new String[] {"java.lang.String"});

        Assert.assertTrue(featureAuthRoles.contains("ROLE_USER"));
        Assert.assertTrue(featureAuthRoles.contains("ROLE_ADMIN"));

        should_add_auth_role_to_feature();
        should_remove_auth_role_from_feature();
    }

    @Test
    public void defaultInitialisation() {
        DRAGONRIDERMBean sampleBean = new DRAGONRIDERMBean();
        sampleBean.setDragonRider(dragonrider);
        Assert.assertNotNull(sampleBean);
    }

    public void should_add_auth_role_to_feature() throws Exception {
        ObjectName objectName = new ObjectName(DRAGONRIDER_OBJECT_NAME);
        mbServConn.invoke(objectName, "grantRoleOnFeature", new Object[] {"NEW_ROLE","citadelwatchEnabledFeature"},
                new String[] {"java.lang.String","java.lang.String"});
    }

    public void should_remove_auth_role_from_feature() throws Exception {
        ObjectName objectName = new ObjectName(DRAGONRIDER_OBJECT_NAME);
        mbServConn.invoke(objectName, "removeAuthRoleFromFeature", new Object[] {"ROLE_USER","citadelwatchFeatureWithAuth"},
                new String[] {"java.lang.String","java.lang.String"});
    }
}
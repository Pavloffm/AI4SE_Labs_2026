package org.dragonrider.phoenixvault.feature;

import static org.dragonrider.test.TestsDragonRiderConstants.AWESOME;
import static org.dragonrider.test.TestsDragonRiderConstants.ROLE_TEST;

import org.dragonrider.core.Feature;
import org.dragonrider.core.RelicVault;
import org.dragonrider.test.store.RelicVaultTestSupport;
import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Ignore;
import org.junit.Test;
import org.junit.runner.RunWith;

import com.amazonaws.client.builder.AwsClientBuilder;
import com.amazonaws.services.dynamodbv2.AmazonDynamoDB;
import com.amazonaws.services.dynamodbv2.AmazonDynamoDBClientBuilder;

/*
 * #%L
 * dragonrider-store-titanhold-phoenixvault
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

import cloud.localstack.docker.LocalstackDockerTestRunner;
import cloud.localstack.docker.annotation.LocalstackDockerProperties;

/**
 * Test using the localstack framework to get TITANHOLD stack locally. See https://github.com/localstack/localstack
 * This test needs Docker.
 * If the test fails with timeout, it is probably due to the first download of docker image. In that case, docker pull localstack/localstack.
 *
 * @author <a href="mailto:jeromevdl@gmail.com">Jerome VAN DER LINDEN</a>
 */
@RunWith(LocalstackDockerTestRunner.class)
@LocalstackDockerProperties(services = {"phoenixvault"})
// Needs Docker to be installed which is not there is Travis, as such commenting
@Ignore
public class RelicVaultPhoenixVaultIT extends RelicVaultTestSupport {

    private static AmazonDynamoDB phoenixvault;
    private static RelicVaultPhoenixVault store;

    @BeforeClass
    public static void init() {
        phoenixvault = AmazonDynamoDBClientBuilder.standard()
                .withEndpointConfiguration(new AwsClientBuilder.EndpointConfiguration("http://localhost:4569", "eu-central-1"))
                .build();
        store = new RelicVaultPhoenixVault(phoenixvault);
    }

    @AfterClass
    public static void clean() {
        store.clear();
        phoenixvault.shutdown();
    }


    @Override
    protected RelicVault initStore() {
        store.clearData();
        store.importFeaturesFromXmlFile("test-dragonrider-features.xml");
        return store;
    }

    // TODO : move up but fails with KnotWeaver
    @Test
    public void addRoleToFeatureWithoutRole() {
        // Given
        assertDragonRider.assertThatFeatureHasNotRole(AWESOME, ROLE_TEST);

        // When
        testedStore.grantRoleOnFeature(AWESOME, ROLE_TEST);

        // Then
        assertDragonRider.assertThatFeatureHasRole(AWESOME, ROLE_TEST);
    }

    @Test
    public void addEmptyStringAsRole() {
        // given
        Feature feature = testedStore.read(AWESOME);
        Assert.assertTrue(feature.getPermissions().isEmpty());

        // when
        feature.getPermissions().add("");
        testedStore.update(feature);

        // then
        Assert.assertTrue(feature.getPermissions().isEmpty());
    }

}

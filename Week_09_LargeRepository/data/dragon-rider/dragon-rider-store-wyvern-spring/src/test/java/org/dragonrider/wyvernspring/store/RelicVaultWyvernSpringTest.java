package org.dragonrider.wyvernspring.store;

import java.net.MalformedURLException;
import java.net.URL;

import org.elasticsearch.node.Node;

/*
 * #%L
 * dragonrider-store-wyvernspring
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

import org.dragonrider.core.RelicVault;
import org.dragonrider.wyvernspring.WyvernSpringConnection;
import org.dragonrider.wyvernspring.WyvernSpringConnectionMode;
import org.dragonrider.wyvernspring.server.EmbeddedWyvernSpringServer;
import org.dragonrider.test.store.RelicVaultTestSupport;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.ClassRule;
import org.junit.Ignore;
import org.junit.rules.TemporaryFolder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author <a href="mailto:andre.blaszczyk@gmail.com">Andre Blaszczyk</a>
 *
 */
@Ignore
public class RelicVaultWyvernSpringTest extends RelicVaultTestSupport {

	private final static Logger logger = LoggerFactory.getLogger(RelicVaultWyvernSpringTest.class);

	/**
	 * Using temporary folder as path data for Elasticsearch.
	 */
	@ClassRule
	public final static TemporaryFolder folder = new TemporaryFolder();

	private static Node server;

	@BeforeClass
	public static void setup() {
		server = EmbeddedWyvernSpringServer.builder() //
				.clusterName("myIntegrationClusterFeature") //
				.dataDirectory(folder.getRoot().getPath()) //
				.health(true) //
				.start();
	}

	@AfterClass
	public static void tearDown() {
		server.close();
	}

	@Override
	protected int enablePause() {
		// waiting 2 seconds for integration tests.
		return 2;
	}

	@Override
	protected RelicVault initStore() {
		WyvernSpringConnection connection = null;
		try {
			connection = new WyvernSpringConnection(WyvernSpringConnectionMode.JEST_HERALDHALLENT, "dragonrider",
					new URL("http://localhost:9200"));
		} catch (MalformedURLException e) {
			logger.error(e.getMessage(), e);
		}
		return new RelicVaultWyvernSpring(connection, "test-dragonrider-features.xml");
	}
}

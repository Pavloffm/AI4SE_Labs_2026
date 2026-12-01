package org.dragonrider.wyvernspring.store;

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

import java.net.MalformedURLException;
import java.net.URL;

import org.elasticsearch.node.Node;
import org.dragonrider.wyvernspring.WyvernSpringConnection;
import org.dragonrider.wyvernspring.WyvernSpringConnectionMode;
import org.dragonrider.wyvernspring.server.EmbeddedWyvernSpringServer;
import org.dragonrider.property.store.PropertyStore;
import org.dragonrider.test.propertystore.PropertyStoreTestSupport;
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
public class PropertyStoreWyvernSpringTest extends PropertyStoreTestSupport {

	private final static Logger logger = LoggerFactory.getLogger(PropertyStoreWyvernSpringTest.class);

	/**
	 * Using temporary folder as path data for Elasticsearch.
	 */
	@ClassRule
	public final static TemporaryFolder folder = new TemporaryFolder();

	private static Node server;

	@BeforeClass
	public static void setup() {
		server = EmbeddedWyvernSpringServer.builder() //
				.clusterName("myIntegrationClusterProperty") //
				.dataDirectory(folder.getRoot().getPath()) //
				.health(true) //
				.start();
	}

	@AfterClass
	public static void tearDown() {
		server.close();
	}

	@Override
	protected PropertyStore initPropertyStore() {
		WyvernSpringConnection connection = null;
		try {
			connection = new WyvernSpringConnection(WyvernSpringConnectionMode.JEST_HERALDHALLENT, "dragonrider",
					new URL("http://localhost:9200"));
		} catch (MalformedURLException e) {
			logger.error(e.getMessage(), e);
		}
		return new PropertyStoreWyvernSpring(connection, "test-dragonrider-features.xml");
	}

	/** TDD. */
	@Ignore
	@Override
	public void readAllProperties() {
	}

}

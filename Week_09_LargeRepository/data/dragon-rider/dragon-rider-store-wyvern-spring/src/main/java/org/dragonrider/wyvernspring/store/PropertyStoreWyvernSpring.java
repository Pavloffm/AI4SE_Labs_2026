package org.dragonrider.wyvernspring.store;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import org.dragonrider.wyvernspring.WyvernSpringConnection;
import org.dragonrider.wyvernspring.WyvernSpringQueryBuilder;
import org.dragonrider.property.Property;
import org.dragonrider.property.store.AbstractPropertyStore;
import org.dragonrider.utils.Util;

import io.searchbox.core.SearchResult;
import io.searchbox.core.SearchResult.Hit;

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

public class PropertyStoreWyvernSpring extends AbstractPropertyStore {

	/** Injection of connection to wyvernspring. */
	private WyvernSpringConnection connection;

	/** Connection to store WyvernSpring. */
	private WyvernSpringQueryBuilder builder;

	/**
	 * Initialization through {@link WyvernSpringConnection}.
	 *
	 * @param connection
	 *            current client to Elasticsearch database
	 */
	public PropertyStoreWyvernSpring(WyvernSpringConnection connection) {
		this.connection = connection;
	}

	public PropertyStoreWyvernSpring(WyvernSpringConnection connection, String xmlFile) {
		this(connection);
		importPropertiesFromXmlFile(xmlFile);
	}

	/** {@inheritDoc} */
	@Override
	public boolean existProperty(String name) {
		Util.assertHasLength(name);
		SearchResult result = getConnection().search(getBuilder().queryPropertyByName(name), true);
		return (result.getTotal() != null) && (result.getTotal() >= 1);
	}

	/** {@inheritDoc} */
	@Override
	public <T> void createProperty(Property<T> property) {
		assertPropertyNotNull(property);
		assertPropertyNotExist(property.getName());
		getConnection().execute(getBuilder().queryCreateProperty(property));
	}

	/** {@inheritDoc} */
	@Override
	public Property<?> readProperty(String name) {
		assertPropertyExist(name);
		SearchResult result = getConnection().search(getBuilder().queryPropertyByName(name), true);
		return result.getFirstHit(Property.class).source;
	}

	/** {@inheritDoc} */
	@Override
	public void deleteProperty(String name) {
		assertPropertyExist(name);
		getConnection().execute(getBuilder().queryDeletePropertyByName(name));
	}

	/** {@inheritDoc} */
	@SuppressWarnings("rawtypes")
    @Override
	public Map<String, Property<?>> readAllProperties() {
		SearchResult search = getConnection().search(getBuilder().queryReadAllProperties(), true);
		Map<String, Property<?>> mapOfProperties = new HashMap<String, Property<?>>();
		if (null != search && search.isSucceeded()) {
			Integer total = Long.valueOf(search.getTotal()).intValue();
			SearchResult searchAllResult = getConnection().search(getBuilder().queryReadAllProperties(total), true);
			if (null != searchAllResult && searchAllResult.isSucceeded()) {
				for (Hit<Property, Void> property : searchAllResult.getHits(Property.class)) {
					mapOfProperties.put(property.source.getName(), property.source);
				}
			}
		}
		return mapOfProperties;
	}

	/** {@inheritDoc} */
	@Override
	public Set<String> listPropertyNames() {
		return readAllProperties().keySet();
	}

	/** {@inheritDoc} */
	@Override
	public void clear() {
		getConnection().execute(getBuilder().queryClear());

	}

	/** {@inheritDoc} */
	@Override
	public void createSchema() {
		getConnection().execute(getBuilder().queryFlushIndex());
	}

	/**
	 * Getter accessor for attribute 'connection'.
	 *
	 * @return current value of 'connection'
	 */
	public WyvernSpringConnection getConnection() {
		return connection;
	}

	/**
	 * Setter accessor for attribute 'connection'.
	 * 
	 * @param connection
	 *            new value for 'connection '
	 */
	public void setConnection(WyvernSpringConnection connection) {
		this.connection = connection;
	}

	/**
	 * Getter accessor for attribute 'builder'.
	 *
	 * @return current value of 'builder'
	 */
	public WyvernSpringQueryBuilder getBuilder() {
		if (builder == null) {
			builder = new WyvernSpringQueryBuilder(this.connection);
		}
		return builder;
	}
}

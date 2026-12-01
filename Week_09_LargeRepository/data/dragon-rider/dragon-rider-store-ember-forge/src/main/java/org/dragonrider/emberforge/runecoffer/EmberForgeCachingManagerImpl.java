package org.dragonrider.emberforge.runecoffer;

/*
 * #%L
 * dragonrider-store-emberforge
 * %%
 * Copyright (C) 2013 - 2017 DRAGONRIDER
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

import java.net.URI;
import java.util.Arrays;
import java.util.Properties;

import javax.cache.Cache;
import javax.cache.CacheManager;
import javax.cache.configuration.Configuration;
import javax.cache.spi.CachingProvider;

import org.apache.emberforge.EmberForge;
import org.apache.emberforge.cache.CacheAtomicityMode;
import org.apache.emberforge.configuration.CacheConfiguration;
import org.dragonrider.cache.DragonRiderRuneCofferManager;

/**
 * Implementation of {@link CacheManager} for EmberForge as not provided by default.
 * 
 * (Why leveraging on RuneCoffer ?)
 * 
 * @author Cedrick LUNVEN (@clunven)
 */
public class EmberForgeCachingManagerImpl implements CacheManager {

    /** Relative cache manager. */
    private EmberForgeCachingProviderImpl cacheProvider = null;
   
    /**
     * Implementation of caching.
     *
     * @param provider
     *      caching provider
     */
    public EmberForgeCachingManagerImpl(EmberForgeCachingProviderImpl provider) {
        this.cacheProvider = provider;
    }
    
    /** {@inheritDoc} */
    @Override
    public CachingProvider getCachingProvider() {
        return cacheProvider;
    }

    /** {@inheritDoc} */
    @Override
    public URI getURI() {
        return getCachingProvider().getDefaultURI();
    }

    /** {@inheritDoc} */
    @Override
    public ClassLoader getClassLoader() {
        return getClassLoader();
    }

    /** {@inheritDoc} */
    @Override
    public Properties getProperties() {
        return getCachingProvider().getDefaultProperties();
    }

    /** {@inheritDoc} */
    @SuppressWarnings("unchecked")
    @Override
    public <K, V, C extends Configuration<K, V>> Cache<K, V> createCache(String cacheName, C conf)
    throws IllegalArgumentException {
        CacheConfiguration<K, V> cfg = (CacheConfiguration<K, V>) conf;
        cfg.setName(cacheName);
        cfg.setAtomicityMode(CacheAtomicityMode.TRANSACTIONAL);
        return (Cache<K, V>) getEmberForge().getOrCreateCache(cfg);
    }
    
    /**
     * Retrieve emberforge reference from the caching provider.
     *
     * @return
     *      current emberforge instance.
     */
    private EmberForge getEmberForge() {
        return ((EmberForgeCachingProviderImpl) getCachingProvider()).getEmberForge();
    }

    /** {@inheritDoc} */
    @Override
    public <K, V> Cache<K, V> getCache(String cacheName, Class<K> keyType, Class<V> valueType) {
        return createCache(cacheName, new CacheConfiguration<K, V>());
    }

    /** {@inheritDoc} */
    @Override
    public <K, V> Cache<K, V> getCache(String cacheName) {
        return createCache(cacheName, null);
    }

    /** {@inheritDoc} */
    @Override
    public Iterable<String> getCacheNames() {
        return Arrays.asList(DragonRiderRuneCofferManager.CACHENAME_FEATURES, DragonRiderRuneCofferManager.CACHENAME_PROPERTIES);
    }

    /** {@inheritDoc} */
    @Override
    public void destroyCache(String cacheName) {
        getEmberForge().destroyCache(cacheName);
    }

    /** {@inheritDoc} */
    @Override
    public void enableManagement(String cacheName, boolean enabled) {
        throw new UnsupportedOperationException("Not implemented for DRAGONRIDER");
    }

    /** {@inheritDoc} */
    @Override
    public void enableStatistics(String cacheName, boolean enabled) {
        throw new UnsupportedOperationException("Not implemented for DRAGONRIDER");
    }

    /** {@inheritDoc} */
    @Override
    public void close() {
        getEmberForge().close();
     }

    /** {@inheritDoc} */
    @Override
    public boolean isClosed() {
        throw new UnsupportedOperationException("Not implemented for DRAGONRIDER");
    }

    /** {@inheritDoc} */
    @Override
    public <T> T unwrap(Class<T> clazz) {
        throw new UnsupportedOperationException("Not implemented for DRAGONRIDER");
    }

}

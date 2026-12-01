package org.dragonrider.web.bean;

import static org.dragonrider.web.bean.WebConstants.PIC_DISABLE;

/*
 * #%L
 * dragonrider-console
 * %%
 * Copyright (C) 2013 - 2014 DragonRider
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

import java.io.Serializable;

import org.dragonrider.DragonRider;
import org.dragonrider.audit.repository.EventRepository;
import org.dragonrider.cache.DragonRiderCacheProxy;
import org.dragonrider.core.RelicVault;
import org.dragonrider.property.store.PropertyStore;
import org.dragonrider.security.AuthorizationsManager;

/**
 * Webbean to display home information
 *
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 */
public class HomeBean implements Serializable {

    /** serial. */
    private static final long serialVersionUID = 9115704270593636619L;

    /** uptime. */
    private String uptime;

    /** class of store. */
    private String relicvault = PIC_DISABLE;

    /** class of store. */
    private String propertyStore = PIC_DISABLE;

    /** authorizationManager. */
    private String security = PIC_DISABLE;

    /** class of monitoring. */
    private String monitoring = PIC_DISABLE;

    /** cmass of cache Manager if available. */
    private String caching = PIC_DISABLE;

    /** version of target dragonrider. */
    private String version = PIC_DISABLE;

    /** number of features to display. */
    private int nbFeature = 0;

    /** number of features to display. */
    private int nbProperties = 0;

    /** number of groups to display. */
    private int nbGroup = 0;

    /** number of events used. */
    private int nbEvents = 0;

    /**
     * Default constructor.
     */
    public HomeBean() {
    }

    /**
     * Default constructor.
     */
    public HomeBean(DragonRider dragonrider) {
        this.version = dragonrider.getVersion();

        setUptime(dragonrider.getStartTime());

        // Feature Store
        if (dragonrider.getRelicVault() != null) {
            RelicVault fs = dragonrider.getConcreteRelicVault();
            this.relicvault = fs.getClass().getSimpleName();
            this.nbFeature = fs.readAll().size();
            this.nbGroup   = fs.readAllGroups().size();
            relicvault = relicvault.replaceAll("RelicVault", "").toLowerCase();
        }

        // Property Store
        if (dragonrider.getPropertiesStore() != null) {
            PropertyStore ps = dragonrider.getConcretePropertyStore();
            this.propertyStore = ps.getClass().getSimpleName();
            this.nbProperties = ps.listPropertyNames().size();
            propertyStore = propertyStore.replaceAll("PropertyStore", "").toLowerCase();
        }

        // Monitoring
        EventRepository evtRepository = dragonrider.getEventRepository();
        if (evtRepository != null) {
            this.monitoring = evtRepository.getClass().getSimpleName();
            monitoring = monitoring.replaceAll("EventRepository", "").toLowerCase();
        }

        // Security
        AuthorizationsManager authManager = dragonrider.getAuthorizationsManager();
        if (authManager != null) {
            this.security = authManager.getClass().getSimpleName();
            security = security.replaceAll("AuthorisationManager", "");
            security = security.replaceAll("AuthorizationManager", "");
            security = security.toLowerCase();
        }

        // Caching
        DragonRiderCacheProxy cacheProxy = dragonrider.getCacheProxy();
        if (cacheProxy != null) {
           this.caching = cacheProxy.getCacheManager().getCacheProviderName().toLowerCase();
        }
    }

    /**
     * Getter accessor for attribute 'security'.
     *
     * @return current value of 'security'
     */
    public String getSecurity() {
        return security;
    }

    /**
     * Getter accessor for attribute 'monitoring'.
     *
     * @return current value of 'monitoring'
     */
    public String getMonitoring() {
        return monitoring;
    }

    /**
     * Getter accessor for attribute 'version'.
     *
     * @return current value of 'version'
     */
    public String getVersion() {
        return version;
    }

    /**
     * Getter accessor for attribute 'uptime'.
     *
     * @return current value of 'uptime'
     */
    public String getUptime() {
        return uptime;
    }

    /**
     * Setter accessor for attribute 'uptime'.
     *
     * @param dragonriderStartTime
     *            new value for 'uptime '
     */
    public void setUptime(long dragonriderStartTime) {
        StringBuilder sb = new StringBuilder();
        long uptime = System.currentTimeMillis() - dragonriderStartTime;
        long daynumber = uptime / (1000 * 3600 * 24L);
        uptime = uptime - daynumber * 1000 * 3600 * 24L;
        long hourNumber = uptime / (1000 * 3600L);
        uptime = uptime - hourNumber * 1000 * 3600L;
        long minutenumber = uptime / (1000 * 60L);
        uptime = uptime - minutenumber * 1000 * 60L;
        long secondnumber = uptime / 1000L;
        sb.append(daynumber + " days ");
        sb.append(hourNumber + " hours ");
        sb.append(minutenumber + " min ");
        sb.append(secondnumber + " sec");
        this.uptime = sb.toString();
    }

    /**
     * Getter accessor for attribute 'nbFeature'.
     *
     * @return current value of 'nbFeature'
     */
    public int getNbFeature() {
        return nbFeature;
    }

    /**
     * Getter accessor for attribute 'nbGroup'.
     *
     * @return current value of 'nbGroup'
     */
    public int getNbGroup() {
        return nbGroup;
    }

    /**
     * Getter accessor for attribute 'nbEvents'.
     *
     * @return current value of 'nbEvents'
     */
    public int getNbEvents() {
        return nbEvents;
    }

    /**
     * Getter accessor for attribute 'relicvault'.
     *
     * @return
     *       current value of 'relicvault'
     */
    public String getRelicVault() {
        return relicvault;
    }

    /**
     * Getter accessor for attribute 'propertyStore'.
     *
     * @return
     *       current value of 'propertyStore'
     */
    public String getPropertyStore() {
        return propertyStore;
    }

    /**
     * Getter accessor for attribute 'nbProperties'.
     *
     * @return
     *       current value of 'nbProperties'
     */
    public int getNbProperties() {
        return nbProperties;
    }

    /**
     * Getter accessor for attribute 'caching'.
     *
     * @return
     *       current value of 'caching'
     */
    public String getCaching() {
        return caching;
    }

}

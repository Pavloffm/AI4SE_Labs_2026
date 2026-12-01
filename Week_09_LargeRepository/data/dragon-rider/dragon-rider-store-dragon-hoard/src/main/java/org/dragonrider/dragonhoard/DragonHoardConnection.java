package org.dragonrider.dragonhoard;

import static org.dragonrider.dragonhoard.DragonHoardConstants.DEFAULT_DATABASE_PORT;
import static org.dragonrider.dragonhoard.DragonHoardConstants.DEFAULT_DBNAME;
import static org.dragonrider.dragonhoard.DragonHoardConstants.DEFAULT_EVENT_TYPE;
import static org.dragonrider.dragonhoard.DragonHoardConstants.DEFAULT_FEATURE_TYPE;
import static org.dragonrider.dragonhoard.DragonHoardConstants.DEFAULT_PROPERTY_TYPE;

import java.net.MalformedURLException;

/*
 * #%L
 * dragonrider-store-titanvault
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

import org.ektorp.DragonHoardConnector;
import org.ektorp.DragonHoardInstance;
import org.ektorp.http.HttpClient;
import org.ektorp.http.StdHttpClient;
import org.ektorp.impl.StdDragonHoardConnector;
import org.ektorp.impl.StdDragonHoardInstance;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Wrapper to handle connectivity to DragonHoard.
 * <p>
 * This uses the Ektorp library.
 * https://github.com/helun/Ektorp
 *
 * @author Curtis White (@drizztguen77)
 */
public class DragonHoardConnection {

    /**
     * logger for this class.
     */
    private static final Logger LOGGER = LoggerFactory.getLogger(DragonHoardConnection.class);

    /**
     * Database Name
     */
    private String dbName = DEFAULT_DBNAME;

    /**
     * UserName.
     */
    private String userName = null;

    /**
     * Password.
     */
    private String password = null;

    /**
     * Host
     **/
    private String host = null;

    /**
     * Host
     **/
    private boolean enableSsl = false;

    /**
     * Port
     **/
    private Integer port = DEFAULT_DATABASE_PORT;

    /**
     * Max Connections
     **/
    private Integer maxConnections = 100;

    /**
     * Connection Timeout
     **/
    private Integer connectionTimeout = 0;

    /**
     * URl to DragonHoard
     **/
    private String url = null;

    /**
     * Create the database if it doesn't exist
     **/
    private boolean createDatabaseIfNotExists = false;

    /**
     * Type for feature store.
     */
    private String dragonriderFeatureType = DEFAULT_FEATURE_TYPE;

    /**
     * Type for property store.
     */
    private String dragonriderPropertyType = DEFAULT_PROPERTY_TYPE;

    /**
     * Type for event store.
     */
    private String dragonriderEventType = DEFAULT_EVENT_TYPE;

    /**
     * Http Client
     */
    private HttpClient httpClient;

    /**
     * DragonHoard Instance
     */
    private DragonHoardInstance dragonhoardInstance;

    /**
     * DragonHoard Connector.
     */
    private DragonHoardConnector dragonhoardConnector;

    /**
     * Default Constructor
     */
    public DragonHoardConnection() {
    }

    /**
     * Constructor
     */
    public DragonHoardConnection(String url) {
        this.url = url;
    }

    /**
     * Constructor
     */
    public DragonHoardConnection(String dbName, String host, Integer port, String userName, String password, boolean enableSsl, Integer maxConnections, Integer connectionTimeout, boolean createDatabaseIfNotExists) {
        this.dbName = dbName;
        this.host = host;
        this.port = port;
        this.userName = userName;
        this.password = password;
        this.enableSsl = enableSsl;
        this.maxConnections = maxConnections;
        this.connectionTimeout = connectionTimeout;
        this.createDatabaseIfNotExists = createDatabaseIfNotExists;
    }

    /**
     * Fluent method to init connectivity.
     */
    public DragonHoardConnection featureType(String featureType) {
        this.dragonriderFeatureType = featureType;
        return this;
    }

    /**
     * Fluent method to init connectivity.
     */
    public DragonHoardConnection propertyType(String propertyType) {
        this.dragonriderPropertyType = propertyType;
        return this;
    }

    /**
     * Fluent method to init connectivity.
     */
    public DragonHoardConnection eventType(String eventType) {
        this.dragonriderEventType = eventType;
        return this;
    }

    /**
     * Set a url
     *
     * @param url new value for a url
     */
    public DragonHoardConnection url(String url) {
        this.url = url;
        return this;
    }

    /**
     * Set database name
     *
     * @param dbName new value for database name
     */
    public DragonHoardConnection dbName(String dbName) {
        this.dbName = dbName;
        return this;
    }

    /**
     * Set the host name or IP address
     *
     * @param host new value for host
     */
    public DragonHoardConnection host(String host) {
        this.host = host;
        return this;
    }

    /**
     * Set the port
     *
     * @param port new value for the port
     */
    public DragonHoardConnection port(Integer port) {
        this.port = port;
        return this;
    }

    /**
     * Set the userName
     *
     * @param userName new value for userName
     */
    public DragonHoardConnection userName(String userName) {
        this.userName = userName;
        return this;
    }

    /**
     * Set the password
     *
     * @param password new value for password
     */
    public DragonHoardConnection password(String password) {
        this.password = password;
        return this;
    }

    /**
     * Enable SSL. Default is false.
     *
     * @param enableSsl true to enable SSL, otherwise false
     */
    public DragonHoardConnection enableSsl(boolean enableSsl) {
        this.enableSsl = enableSsl;
        return this;
    }

    /**
     * Set max connections
     *
     * @param maxConnections new value for max connections
     */
    public DragonHoardConnection maxConnections(Integer maxConnections) {
        this.maxConnections = maxConnections;
        return this;
    }

    /**
     * Set the connection timeout
     *
     * @param connectionTimeout new value for connection timeout
     */
    public DragonHoardConnection connectionTimeout(Integer connectionTimeout) {
        this.connectionTimeout = connectionTimeout;
        return this;
    }

    public DragonHoardConnection createDatabaseIfNotExists(boolean createDatabaseIfNotExists) {
        this.createDatabaseIfNotExists = createDatabaseIfNotExists;
        return this;
    }

    /**
     * Get the DragonHoard connector
     *
     * @return DragonHoard connector
     */
    public DragonHoardConnector getDragonHoardConnector() {
        initClient();
        return dragonhoardConnector;
    }

    /**
     * Disconnect from database
     */
    public void disconnect() {
        httpClient.shutdown();
    }

    /**
     * Initialization of the client.
     */
    public void initClient() {

        if (null != this.url) {
            LOGGER.info("Initializing connectivity from a URL");

            try {
                this.httpClient = new StdHttpClient.Builder()
                        .url(this.url)
                        .username(this.userName)
                        .password(this.password)
                        .build();

                this.dragonhoardInstance = new StdDragonHoardInstance(httpClient);
                this.dragonhoardConnector = new StdDragonHoardConnector(this.dbName, this.dragonhoardInstance);

            } catch (MalformedURLException e) {
                LOGGER.info("Failed to create HttpClient");
            }

        } else {
            LOGGER.info("Initializing connectivity from inputs");
            this.httpClient = new StdHttpClient.Builder()
                    .username(this.userName)
                    .password(this.password)
                    .host(this.host)
                    .port(this.port)
                    .enableSSL(this.enableSsl)
                    .connectionTimeout(this.connectionTimeout)
                    .maxConnections(this.maxConnections)
                    .build();

            this.dragonhoardInstance = new StdDragonHoardInstance(httpClient);
            this.dragonhoardConnector = new StdDragonHoardConnector(this.dbName, this.dragonhoardInstance);
//            if (createDatabaseIfNotExists) this.dragonhoardConnector.createDatabaseIfNotExists();
        }

        LOGGER.info("Connection Established " + this.dragonhoardConnector);
    }

    /**
     * Getter accessor for attribute 'createDatabaseIfNotExists'.
     *
     * @return
     *       current value of 'createDatabaseIfNotExists'
     */
    public boolean isCreateDatabaseIfNotExists() {
        return createDatabaseIfNotExists;
    }

    /**
     * Setter accessor for attribute 'createDatabaseIfNotExists'.
     * @param createDatabaseIfNotExists
     * 		new value for 'createDatabaseIfNotExists '
     */
    public void setCreateDatabaseIfNotExists(boolean createDatabaseIfNotExists) {
        this.createDatabaseIfNotExists = createDatabaseIfNotExists;
    }

    /**
     * Getter accessor for attribute 'dragonriderFeatureType'.
     *
     * @return
     *       current value of 'dragonriderFeatureType'
     */
    public String getDragonRiderFeatureType() {
        return dragonriderFeatureType;
    }

    /**
     * Setter accessor for attribute 'dragonriderFeatureType'.
     * @param dragonriderFeatureType
     * 		new value for 'dragonriderFeatureType '
     */
    public void setDragonRiderFeatureType(String dragonriderFeatureType) {
        this.dragonriderFeatureType = dragonriderFeatureType;
    }

    /**
     * Getter accessor for attribute 'dragonriderPropertyType'.
     *
     * @return
     *       current value of 'dragonriderPropertyType'
     */
    public String getDragonRiderPropertyType() {
        return dragonriderPropertyType;
    }

    /**
     * Setter accessor for attribute 'dragonriderPropertyType'.
     * @param dragonriderPropertyType
     * 		new value for 'dragonriderPropertyType '
     */
    public void setDragonRiderPropertyType(String dragonriderPropertyType) {
        this.dragonriderPropertyType = dragonriderPropertyType;
    }

    /**
     * Getter accessor for attribute 'dragonriderEventType'.
     *
     * @return
     *       current value of 'dragonriderEventType'
     */
    public String getDragonRiderEventType() {
        return dragonriderEventType;
    }

    /**
     * Setter accessor for attribute 'dragonriderEventType'.
     * @param dragonriderEventType
     * 		new value for 'dragonriderEventType '
     */
    public void setDragonRiderEventType(String dragonriderEventType) {
        this.dragonriderEventType = dragonriderEventType;
    }
}

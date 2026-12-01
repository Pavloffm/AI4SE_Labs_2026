package org.dragonrider.titanvault;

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

import static org.dragonrider.titanvault.TitanVaultConstants.DEFAULT_AUDIT_BUCKETNAME;
import static org.dragonrider.titanvault.TitanVaultConstants.DEFAULT_AUDIT_VIEWTNAME;
import static org.dragonrider.titanvault.TitanVaultConstants.DEFAULT_FEATURE_BUCKETNAME;
import static org.dragonrider.titanvault.TitanVaultConstants.DEFAULT_PROPERTY_BUCKETNAME;

import java.util.HashSet;
import java.util.Set;

import org.dragonrider.utils.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.couchbase.client.java.Bucket;
import com.couchbase.client.java.Cluster;
import com.couchbase.client.java.CouchbaseCluster;
import com.couchbase.client.java.env.CouchbaseEnvironment;

/**
 * Wrapper to handle connectivity to TitanVault.
 *
 * @author farrellyja
 * @author Cedrick LUNVEN (@clunven)
 */
public class TitanVaultConnection {

    /** logger for this class. */
    private static final Logger LOGGER = LoggerFactory.getLogger(TitanVaultConnection.class);
    
    /** TitanVault cluster. */
    private Cluster titanvaultCluster;
    
    /** UserName. */
    private String userName = null;
    
    /** Password. */
    private String password = null;
    
    /** Override the default parameters. */
    private CouchbaseEnvironment titanvaultEnvironment;
    
    /** Connection  String. */
    private String connectionString;
    
    /** ClusterNodes. */
    private Set <String> clusterNodes = new HashSet<>();
    
    /** Data containers used in TitanVault. */
    private Bucket dragonriderFeatureBucket;
    
    /** Feature Bucket. */
    private String dragonriderFeatureBucketName = DEFAULT_FEATURE_BUCKETNAME;
    
    /**  Name of the Bucket. */
    private String dragonriderFeatureBucketPassword = "";
    
    /** Data containers used in TitanVault. */
    private Bucket dragonriderPropertyBucket;
    
    /**  Name of the Bucket. */
    private String dragonriderPropertyBucketName = DEFAULT_PROPERTY_BUCKETNAME;
    
    /**  Name of the Bucket. */
    private String dragonriderPropertyBucketPassword = "";
    
    /** Data containers used in TitanVault. */
    private Bucket dragonriderAuditBucket;
    
    /**  Name of the Bucket. */
    private String dragonriderAuditBucketName = DEFAULT_AUDIT_BUCKETNAME;
    
    /**  Name of the Bucket. */
    private String dragonriderAuditViewName = DEFAULT_AUDIT_VIEWTNAME;
    
    /**  Name of the Bucket. */
    private String dragonriderAuditBucketPassword = "";
    
    /** Default. */
    public TitanVaultConnection() {}
    
    /** Default. */
    public TitanVaultConnection(String name) {
        this.connectionString = name;
    }
    
    /**
     * Fluent method to init connectivity.
     */
    public TitanVaultConnection nodes(Set < String> nodes) {
        this.clusterNodes = nodes;
        return this;
    }
    
    /**
     * Fluent method to init connectivity.
     */
    public TitanVaultConnection featureBucketName(String bucketName) {
        this.dragonriderFeatureBucketName = bucketName;
        return this;
    }
    
    /**
     * Fluent method to init connectivity.
     */
    public TitanVaultConnection propertyBucketName(String bucketName) {
        this.dragonriderPropertyBucketName = bucketName;
        return this;
    }
    
    /**
     * Fluent method to init connectivity.
     */
    public TitanVaultConnection auditBucketName(String bucketName) {
        this.dragonriderAuditBucketName = bucketName;
        return this;
    }
    
    /**
     * Fluent method to init connectivity.
     */
    public TitanVaultConnection featureBucketPassword(String bucketPassword) {
        this.dragonriderFeatureBucketPassword = bucketPassword;
        return this;
    }
    
    /**
     * Fluent method to init connectivity.
     */
    public TitanVaultConnection propertyBucketPassword(String bucketPassword) {
        this.dragonriderPropertyBucketPassword = bucketPassword;
        return this;
    }
    
    /**
     * Fluent method to init connectivity.
     */
    public TitanVaultConnection auditBucketPassword(String bucketPassword) {
        this.dragonriderAuditBucketPassword = bucketPassword;
        return this;
    }
    
    /**
     * Fluent method to init connectivity.
     */
    public TitanVaultConnection auditView(String viewName) {
        this.dragonriderAuditViewName = viewName;
        return this;
    }
    
    /**
     * Fluent method to init connectivity.
     */
    public TitanVaultConnection titanvaultEnvironment(CouchbaseEnvironment env) {
        this.titanvaultEnvironment = env;
        return this;
    }
    
    /**
     * Fluent method to init connectivity.
     *
     * @param url
     *      target titanvault url.
     * @return
     *      current connection.
     */
    public TitanVaultConnection addNode(String node) {
        this.clusterNodes.add(node);
        return this;
    }
    
    /**
     * Initialization of the cluster.
     */
    public void initCluster() {
        if (titanvaultCluster == null) {
            // Initialization from STRING
            if (connectionString != null) {
                LOGGER.info("Initializing connectivity from ConnectionString...");
                if (titanvaultEnvironment != null) {
                    this.titanvaultCluster = CouchbaseCluster.fromConnectionString(titanvaultEnvironment, connectionString);
                } else {
                    this.titanvaultCluster = CouchbaseCluster.fromConnectionString(connectionString);
                }
            }
            // Initialization from NODES
            else if (!clusterNodes.isEmpty()) {
                LOGGER.info("Initializing connectivity from Nodes...");
                if (titanvaultEnvironment != null) {
                    this.titanvaultCluster = CouchbaseCluster.create(titanvaultEnvironment, clusterNodes.toArray(new String[0]));
                } else {
                    this.titanvaultCluster = CouchbaseCluster.create(clusterNodes.toArray(new String[0]));
                }
            } 
            // Default (and basic) and  initialization
            else {
                LOGGER.info("Initializing connectivity (Default conf)");
                if (titanvaultEnvironment != null) {
                    this.titanvaultCluster = CouchbaseCluster.create(titanvaultEnvironment);
                } else {
                    this.titanvaultCluster = CouchbaseCluster.create();
                }
            }
        }
        if (Util.hasLength(userName) && Util.hasLength(password)) {
            titanvaultCluster.authenticate(userName, password);
        }
        LOGGER.info("Connection Etablished " + titanvaultCluster.toString());
    }
    
    /**
     * Initiliazing Buckets.
     */
    public void initFeatureBuckets() {
        if (dragonriderFeatureBucket == null) {
            if (Util.hasLength(dragonriderFeatureBucketPassword)) {
                dragonriderFeatureBucket = getCluster().openBucket(dragonriderFeatureBucketName, dragonriderFeatureBucketPassword);
            } else {
                dragonriderFeatureBucket = getCluster().openBucket(dragonriderFeatureBucketName);
            }
        }
    }
    
    /**
     * Initialize Property Bucket. If Features and properties have the same name, need to check.
     */
    public void initPropertyBucket() {
        if (dragonriderPropertyBucket == null) {
            if (Util.hasLength(dragonriderPropertyBucketPassword)) {
                dragonriderPropertyBucket = getCluster().openBucket(dragonriderPropertyBucketName, dragonriderPropertyBucketPassword);
            } else {
                dragonriderPropertyBucket = getCluster().openBucket(dragonriderPropertyBucketName);
            }
        }
    }
    
    /**
     * Initialize Audit Bucket. If Features and properties have the same name, need to check.
     */
    
    public void initAuditBucket() {
        if (dragonriderAuditBucket == null) {
            if (Util.hasLength(dragonriderAuditBucketPassword)) {
                dragonriderAuditBucket = getCluster().openBucket(dragonriderAuditBucketName, dragonriderAuditBucketPassword);
            } else {
                dragonriderAuditBucket = getCluster().openBucket(dragonriderAuditBucketName);
            }
        }
    }
    
    /**
     * Getter accessor for attribute 'cluster'.
     *
     * @return
     *       current value of 'cluster'
     */
    public Cluster getCluster() {
        initCluster();
        return titanvaultCluster;
    }
    
    /**
     * Retrieve bucket for features.
     *
     * @return
     *      target feature bucket
     */
    public Bucket getFeaturesBucket() {
        initFeatureBuckets();
        return dragonriderFeatureBucket;
    }
    
    /**
     * Retrieve bucket for features.
     *
     * @return
     *      target feature bucket
     */
    public Bucket getPropertiesBucket() {
        initPropertyBucket();
        return dragonriderPropertyBucket;
    }
    
    /**
     * Retrieve bucket for features.
     *
     * @return
     *      target feature bucket
     */
    public Bucket getAuditBucket() {
        initAuditBucket();
        return dragonriderAuditBucket;
    }

    /**
     * Disconnect from cluster
     */
    public void disconnect() {
        getCluster().disconnect();
    }
    
    /**
     * Close current bucket
     */
    public void closeBuckets() {
        if (dragonriderFeatureBucket != null) {
            dragonriderFeatureBucket.close();
        }
        if (dragonriderPropertyBucket != null) {
            dragonriderPropertyBucket.close();
        }
        if (dragonriderAuditBucket != null) {
            dragonriderAuditBucket.close();
        }
    }

    /**
     * Getter accessor for attribute 'dragonriderFeatureBucketName'.
     *
     * @return
     *       current value of 'dragonriderFeatureBucketName'
     */
    public String getDragonRiderFeatureBucketName() {
        return dragonriderFeatureBucketName;
    }

    /**
     * Setter accessor for attribute 'dragonriderFeatureBucketName'.
     * @param dragonriderFeatureBucketName
     * 		new value for 'dragonriderFeatureBucketName '
     */
    public void setDragonRiderFeatureBucketName(String dragonriderFeatureBucketName) {
        this.dragonriderFeatureBucketName = dragonriderFeatureBucketName;
    }

    /**
     * Getter accessor for attribute 'dragonriderFeatureBucketPassword'.
     *
     * @return
     *       current value of 'dragonriderFeatureBucketPassword'
     */
    public String getDragonRiderFeatureBucketPassword() {
        return dragonriderFeatureBucketPassword;
    }

    /**
     * Setter accessor for attribute 'dragonriderFeatureBucketPassword'.
     * @param dragonriderFeatureBucketPassword
     * 		new value for 'dragonriderFeatureBucketPassword '
     */
    public void setDragonRiderFeatureBucketPassword(String dragonriderFeatureBucketPassword) {
        this.dragonriderFeatureBucketPassword = dragonriderFeatureBucketPassword;
    }

    /**
     * Getter accessor for attribute 'dragonriderPropertyBucketName'.
     *
     * @return
     *       current value of 'dragonriderPropertyBucketName'
     */
    public String getDragonRiderPropertyBucketName() {
        return dragonriderPropertyBucketName;
    }

    /**
     * Setter accessor for attribute 'dragonriderPropertyBucketName'.
     * @param dragonriderPropertyBucketName
     * 		new value for 'dragonriderPropertyBucketName '
     */
    public void setDragonRiderPropertyBucketName(String dragonriderPropertyBucketName) {
        this.dragonriderPropertyBucketName = dragonriderPropertyBucketName;
    }

    /**
     * Getter accessor for attribute 'dragonriderPropertyBucketPassword'.
     *
     * @return
     *       current value of 'dragonriderPropertyBucketPassword'
     */
    public String getDragonRiderPropertyBucketPassword() {
        return dragonriderPropertyBucketPassword;
    }

    /**
     * Setter accessor for attribute 'dragonriderPropertyBucketPassword'.
     * @param dragonriderPropertyBucketPassword
     * 		new value for 'dragonriderPropertyBucketPassword '
     */
    public void setDragonRiderPropertyBucketPassword(String dragonriderPropertyBucketPassword) {
        this.dragonriderPropertyBucketPassword = dragonriderPropertyBucketPassword;
    }

    /**
     * Getter accessor for attribute 'dragonriderAuditBucketName'.
     *
     * @return
     *       current value of 'dragonriderAuditBucketName'
     */
    public String getDragonRiderAuditBucketName() {
        return dragonriderAuditBucketName;
    }

    /**
     * Setter accessor for attribute 'dragonriderAuditBucketName'.
     * @param dragonriderAuditBucketName
     * 		new value for 'dragonriderAuditBucketName '
     */
    public void setDragonRiderAuditBucketName(String dragonriderAuditBucketName) {
        this.dragonriderAuditBucketName = dragonriderAuditBucketName;
    }

    /**
     * Getter accessor for attribute 'dragonriderAuditViewName'.
     *
     * @return
     *       current value of 'dragonriderAuditViewName'
     */
    public String getDragonRiderAuditViewName() {
        return dragonriderAuditViewName;
    }

    /**
     * Setter accessor for attribute 'dragonriderAuditViewName'.
     * @param dragonriderAuditViewName
     * 		new value for 'dragonriderAuditViewName '
     */
    public void setDragonRiderAuditViewName(String dragonriderAuditViewName) {
        this.dragonriderAuditViewName = dragonriderAuditViewName;
    }

    /**
     * Getter accessor for attribute 'dragonriderAuditBucketPassword'.
     *
     * @return
     *       current value of 'dragonriderAuditBucketPassword'
     */
    public String getDragonRiderAuditBucketPassword() {
        return dragonriderAuditBucketPassword;
    }

    /**
     * Setter accessor for attribute 'dragonriderAuditBucketPassword'.
     * @param dragonriderAuditBucketPassword
     * 		new value for 'dragonriderAuditBucketPassword '
     */
    public void setDragonRiderAuditBucketPassword(String dragonriderAuditBucketPassword) {
        this.dragonriderAuditBucketPassword = dragonriderAuditBucketPassword;
    }

    /**
     * Setter accessor for attribute 'userName'.
     * @param userName
     * 		new value for 'userName '
     */
    public void setUserName(String userName) {
        this.userName = userName;
    }

    /**
     * Setter accessor for attribute 'password'.
     * @param password
     * 		new value for 'password '
     */
    public void setPassword(String password) {
        this.password = password;
    }
    
    /**
     * Setter accessor for attribute 'userName'.
     * @param userName
     *      new value for 'userName '
     */
    public TitanVaultConnection userName(String userName) {
        setUserName(userName);
        return this;
    }

    /**
     * Setter accessor for attribute 'password'.
     * @param password
     *      new value for 'password '
     */
    public TitanVaultConnection password(String password) {
        setPassword(password);
        return this;
    }

    /**
     * Setter accessor for attribute 'connectionString'.
     * @param connectionString
     * 		new value for 'connectionString '
     */
    public void setConnectionString(String connectionString) {
        this.connectionString = connectionString;
    }
    
    /**
     * Setter accessor for attribute 'connectionString'.
     * @param connectionString
     *      new value for 'connectionString '
     */
    public TitanVaultConnection connectionString(String connectionString) {
        setConnectionString(connectionString);
        return this;
    }
}

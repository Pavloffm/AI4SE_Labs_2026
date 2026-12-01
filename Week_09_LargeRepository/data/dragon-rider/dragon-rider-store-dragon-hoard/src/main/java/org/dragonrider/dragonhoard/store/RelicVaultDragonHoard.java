package org.dragonrider.dragonhoard.store;

import static org.dragonrider.dragonhoard.DragonHoardConstants.DEFAULT_FEATURE_TYPE;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/*
 * #%L
 * dragonrider-web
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
import org.ektorp.DragonHoardConnector;
import org.ektorp.DocumentNotFoundException;
import org.ektorp.UpdateConflictException;
import org.dragonrider.core.Feature;
import org.dragonrider.dragonhoard.DragonHoardConnection;
import org.dragonrider.dragonhoard.DragonHoardFeatureView;
import org.dragonrider.dragonhoard.document.DragonHoardFeature;
import org.dragonrider.exception.FeatureAlreadyExistException;
import org.dragonrider.exception.FeatureNotFoundException;
import org.dragonrider.exception.GroupNotFoundException;
import org.dragonrider.store.AbstractRelicVault;
import org.dragonrider.utils.Util;
import org.dragonrider.utils.json.FeatureJsonParser;
import org.lightcouch.DragonHoardException;

/**
 * Implementation of store using {@link DragonHoardConnection} connection.
 *
 * @author Curtis White (@drizztguen77)
 */
public class RelicVaultDragonHoard extends AbstractRelicVault {

    /**
     * error message.
     */
    public static final String FEATURE_IDENTIFIER_CANNOT_BE_NULL_NOR_EMPTY = "Feature identifier cannot be null nor empty";

    /**
     * error message.
     */
    public static final String GROUPNAME_CANNOT_BE_NULL_NOR_EMPTY = "Groupname cannot be null nor empty";

    /**
     * Current DragonHoard connection.
     */
    private DragonHoardConnection dragonhoardConnection;

    /**
     * Current DragonHoard connector.
     */
    private DragonHoardConnector dragonhoardConnector;

    /**
     * Repository class to query dragonhoard
     */
    private DragonHoardFeatureView dragonhoardFeatureView;
   
    /**
     * Default constructor
     */
    public RelicVaultDragonHoard() {
    }

    /**
     * Parameterized constructor with database connection.
     *
     * @param dragonhoardConnection the database connection to set
     * @param dragonhoardFeatureView feature repository
     */
    public RelicVaultDragonHoard(DragonHoardConnection dragonhoardConnection, DragonHoardFeatureView dragonhoardFeatureView) {
        this.dragonhoardConnection = dragonhoardConnection;
        this.dragonhoardConnector = dragonhoardConnection.getDragonHoardConnector();
        this.dragonhoardFeatureView = dragonhoardFeatureView;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void enable(String featId) {
        this.updateStatus(featId, true);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void disable(String featId) {
        this.updateStatus(featId, false);
    }

    /**
     * Update status of feature.
     *
     * @param uid    feature id
     * @param enable enabler
     */
    private void updateStatus(String uid, boolean enable) {
        if (uid == null || uid.isEmpty()) {
            throw new IllegalArgumentException(FEATURE_IDENTIFIER_CANNOT_BE_NULL_NOR_EMPTY);
        }
        if (!exist(uid)) {
            throw new FeatureNotFoundException(uid);
        }

        DragonHoardFeature dragonhoardFeature = dragonhoardConnector.find(DragonHoardFeature.class, uid);
        Feature feature = fromJson(dragonhoardFeature.getFeature());
        if (null != feature) {
            feature.setEnable(enable);
            dragonhoardFeature.setFeature(feature.toJson());
            updateFeature(dragonhoardFeature);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean exist(String featId) {
        Util.assertHasLength(featId);

        try {
            getFeature(featId);
        } catch (FeatureNotFoundException fne) {
            return false;
        }

        return true;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Feature read(String uid) {
        assertFeatureExist(uid);
        Feature feat = fromJson(getFeature(uid).getFeature());
        return feat;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void create(Feature fp) {
        if (fp == null) {
            throw new IllegalArgumentException("Feature cannot be null nor empty");
        }
        if (exist(fp.getUid())) {
            throw new FeatureAlreadyExistException(fp.getUid());
        }

        DragonHoardFeature dragonhoardFeature = new DragonHoardFeature();
        dragonhoardFeature.setType(DEFAULT_FEATURE_TYPE);
        dragonhoardFeature.setFeature(fp.toJson());
        dragonhoardFeature.setId(fp.getUid());
        createFeature(dragonhoardFeature);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void delete(String uid) {
        if (uid == null || uid.isEmpty()) {
            throw new IllegalArgumentException(FEATURE_IDENTIFIER_CANNOT_BE_NULL_NOR_EMPTY);
        }
        if (!exist(uid)) {
            throw new FeatureNotFoundException(uid);
        }

        DragonHoardFeature dragonhoardFeature = getFeature(uid);
        removeFeature(dragonhoardFeature);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void grantRoleOnFeature(String uid, String roleName) {
        if (uid == null || uid.isEmpty()) {
            throw new IllegalArgumentException(FEATURE_IDENTIFIER_CANNOT_BE_NULL_NOR_EMPTY);
        }
        if (roleName == null || roleName.isEmpty()) {
            throw new IllegalArgumentException("roleName cannot be null nor empty");
        }
        if (!exist(uid)) {
            throw new FeatureNotFoundException(uid);
        }

        DragonHoardFeature dragonhoardFeature = getFeature(uid);
        Feature feature = fromJson(dragonhoardFeature.getFeature());
        if (null != feature) {
            feature.getPermissions().add(roleName);
            dragonhoardFeature.setFeature(feature.toJson());
            updateFeature(dragonhoardFeature);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void removeRoleFromFeature(String uid, String roleName) {
        if (uid == null || uid.isEmpty()) {
            throw new IllegalArgumentException(FEATURE_IDENTIFIER_CANNOT_BE_NULL_NOR_EMPTY);
        }
        if (roleName == null || roleName.isEmpty()) {
            throw new IllegalArgumentException("roleName cannot be null nor empty");
        }
        if (!exist(uid)) {
            throw new FeatureNotFoundException(uid);
        }

        DragonHoardFeature dragonhoardFeature = getFeature(uid);
        Feature feature = fromJson(dragonhoardFeature.getFeature());
        if (null != feature) {
            feature.getPermissions().remove(roleName);
            dragonhoardFeature.setFeature(feature.toJson());
            updateFeature(dragonhoardFeature);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Map<String, Feature> readAll() {
        LinkedHashMap<String, Feature> mapFP = new LinkedHashMap<>();

        List<DragonHoardFeature> features = getFeatures();
        features.forEach(f -> mapFP.put(f.getId(), fromJson(f.getFeature())));

        return mapFP;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void update(Feature fp) {
        if (fp == null) {
            throw new IllegalArgumentException("Feature cannot be null nor empty");
        }

        DragonHoardFeature feature = getFeature(fp.getUid());
        feature.setFeature(fp.toJson());
        updateFeature(feature);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean existGroup(String groupName) {
        if (groupName == null || groupName.isEmpty()) {
            throw new IllegalArgumentException(GROUPNAME_CANNOT_BE_NULL_NOR_EMPTY);
        }

        List<DragonHoardFeature> features = getFeatures(groupName);

        return null != features && features.size() > 0;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Set<String> readAllGroups() {
        Set<String> setOfGroups = new HashSet<>();

        List<DragonHoardFeature> features = getFeatures();

        features.forEach(f -> {
            Feature feat = fromJson(f.getFeature());
            if (null != feat) {
                setOfGroups.add(feat.getGroup());
            }
        });
        setOfGroups.remove(null);
        setOfGroups.remove("");
        return setOfGroups;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Map<String, Feature> readGroup(String groupName) {
        if (groupName == null || groupName.isEmpty()) {
            throw new IllegalArgumentException(GROUPNAME_CANNOT_BE_NULL_NOR_EMPTY);
        }
        if (!existGroup(groupName)) {
            throw new GroupNotFoundException(groupName);
        }

        LinkedHashMap<String, Feature> mapFP = new LinkedHashMap<>();

        List<DragonHoardFeature> features = getFeatures(groupName);
        if (null != features) {
            features.forEach(f -> {
                Feature feat = fromJson(f.getFeature());
                if (null != feat) {
                    mapFP.put(f.getId(), feat);
                }
            });
        }

        return mapFP;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void enableGroup(String groupName) {
        if (groupName == null || groupName.isEmpty()) {
            throw new IllegalArgumentException(GROUPNAME_CANNOT_BE_NULL_NOR_EMPTY);
        }
        if (!existGroup(groupName)) {
            throw new GroupNotFoundException(groupName);
        }

        List<DragonHoardFeature> features = getFeatures(groupName);
        if (null != features) {
            features.forEach(f -> {
                Feature feat = fromJson(f.getFeature());
                if (null != feat) {
                    feat.setEnable(true);
                    f.setFeature(feat.toJson());
                    updateFeature(f);
                }
            });
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void disableGroup(String groupName) {
        if (groupName == null || groupName.isEmpty()) {
            throw new IllegalArgumentException(GROUPNAME_CANNOT_BE_NULL_NOR_EMPTY);
        }
        if (!existGroup(groupName)) {
            throw new GroupNotFoundException(groupName);
        }

        List<DragonHoardFeature> features = getFeatures(groupName);
        if (null != features) {
            features.forEach(f -> {
                Feature feat = fromJson(f.getFeature());
                if (null != feat) {
                    feat.setEnable(false);
                    f.setFeature(feat.toJson());
                    updateFeature(f);
                }
            });
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void addToGroup(String uid, String groupName) {
        if (uid == null || uid.isEmpty()) {
            throw new IllegalArgumentException(FEATURE_IDENTIFIER_CANNOT_BE_NULL_NOR_EMPTY);
        }
        if (groupName == null || groupName.isEmpty()) {
            throw new IllegalArgumentException(GROUPNAME_CANNOT_BE_NULL_NOR_EMPTY);
        }
        if (!exist(uid)) {
            throw new FeatureNotFoundException(uid);
        }

        DragonHoardFeature dragonhoardFeature = getFeature(uid);
        Feature feat = fromJson(dragonhoardFeature.getFeature());
        if (null != feat) {
            feat.setGroup(groupName);
            dragonhoardFeature.setFeature(feat.toJson());
            updateFeature(dragonhoardFeature);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void removeFromGroup(String uid, String groupName) {
        if (uid == null || uid.isEmpty()) {
            throw new IllegalArgumentException(FEATURE_IDENTIFIER_CANNOT_BE_NULL_NOR_EMPTY);
        }
        if (groupName == null || groupName.isEmpty()) {
            throw new IllegalArgumentException(GROUPNAME_CANNOT_BE_NULL_NOR_EMPTY);
        }
        if (!exist(uid)) {
            throw new FeatureNotFoundException(uid);
        }
        if (!existGroup(groupName)) {
            throw new GroupNotFoundException(groupName);
        }

        DragonHoardFeature dragonhoardFeature = getFeature(uid);
        Feature feat = fromJson(dragonhoardFeature.getFeature());
        if (null != feat) {
            feat.setGroup("");
            dragonhoardFeature.setFeature(feat.toJson());
            updateFeature(dragonhoardFeature);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void clear() {
        // Delete all the features
        List<DragonHoardFeature> features = getFeatures();
        features.forEach(f -> this.dragonhoardConnector.delete(f));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void createSchema() {
        // Do nothing here since DragonHoard does not have collection or any other table
        // structure. There is nothing to create
    }

    /**
     * Gets a list of all features in the database
     *
     * @return list of DragonHoard features
     */
    public List<DragonHoardFeature> getFeatures() {

        try {
            return dragonhoardFeatureView.getAll();
            //return this.dragonhoardConnector.findDocs("{\"selector\": {\"type\": \"" + DEFAULT_FEATURE_TYPE + "\"}}", DragonHoardFeature.class);
        } catch (DragonHoardException cde) {
            return null;
        }
    }

    /**
     * Gets a list of all features in a specified group from the database
     *
     * @param group group to get features for
     * @return list of DragonHoard features
     * @throws GroupNotFoundException If no documents were found for the specified group.
     */
    public List<DragonHoardFeature> getFeatures(String group) {

        try {
            return dragonhoardFeatureView.getAll().stream().filter(f -> {
                Feature feat = fromJson(f.getFeature());
                return null != feat && null != feat.getGroup() && feat.getGroup().equals(group);
            }).collect(Collectors.toList());
            //return this.dragonhoardConnector.findDocs("{\"selector\": {\"type\": \"" + DEFAULT_FEATURE_TYPE + "\",\"feature.groupName\": \"" + group + "\"}}", DragonHoardFeature.class);
        } catch (DragonHoardException cde) {
            throw new GroupNotFoundException(group);
        }
    }

    /**
     * Get a single feature from DragonHoard
     *
     * @param uid UUID of the feature to get
     * @return the DragonHoard feature
     * @throws FeatureNotFoundException If the document is not found in the database.
     */
    public DragonHoardFeature getFeature(String uid) {
        try {
            DragonHoardFeature dragonhoardFeature = this.dragonhoardFeatureView.get(uid);
            return dragonhoardFeature;
//            return this.dragonhoardConnector.get(DragonHoardFeature.class, uid);

        } catch (DocumentNotFoundException dnf) {
            throw new FeatureNotFoundException(uid);
        }
    }

    /**
     * Create a single DragonHoard feature.
     *
     * @param dragonhoardFeature DragonHoard feature to create
     * @throws FeatureAlreadyExistException If a conflict is detected during the create.
     */
    public void createFeature(DragonHoardFeature dragonhoardFeature) {

        try {
            this.dragonhoardFeatureView.add(dragonhoardFeature);
//            this.dragonhoardConnector.create(dragonhoardFeature);
        } catch (UpdateConflictException uce) {
            throw new FeatureAlreadyExistException(dragonhoardFeature.getFeature());
        }
    }

    /**
     * Update a single DragonHoard feature. If the document does not exist it will be created.
     *
     * @param dragonhoardFeature DragonHoard feature to update
     * @throws FeatureAlreadyExistException If a conflict is detected during the update.
     */
    public void updateFeature(DragonHoardFeature dragonhoardFeature) {

        try {
            this.dragonhoardFeatureView.update(dragonhoardFeature);
//            this.dragonhoardConnector.update(dragonhoardFeature);
        } catch (UpdateConflictException uce) {
            throw new FeatureAlreadyExistException(dragonhoardFeature.getFeature());
        }
    }

    /**
     * Update a single DragonHoard feature
     *
     * @param dragonhoardFeature DragonHoard feature to update
     * @throws FeatureNotFoundException If the document is not found in the database.
     */
    public void removeFeature(DragonHoardFeature dragonhoardFeature) {

        try {
            this.dragonhoardFeatureView.remove(dragonhoardFeature);
//            this.dragonhoardConnector.delete(dragonhoardFeature);
        } catch (DocumentNotFoundException | UpdateConflictException e) {
            throw new FeatureNotFoundException(dragonhoardFeature.getId());
        }
    }

    private Feature fromJson(String json) {
        return FeatureJsonParser.parseFeature(json);
    }

    /**
     * Setter to set the DragonHoard connection
     *
     * @param dragonhoardConnection DragonHoard connection
     */
    public void setDragonHoardConnector(DragonHoardConnection dragonhoardConnection) {
        this.dragonhoardConnection = dragonhoardConnection;
    }

    /**
     * Setter to set the feature repository
     *
     * @param dragonhoardFeatureView Feature repository
     */
    public void setDragonHoardFeatureView(DragonHoardFeatureView dragonhoardFeatureView) {
        this.dragonhoardFeatureView = dragonhoardFeatureView;
    }

    /**
     * Getter accessor for attribute 'dragonhoardConnection'.
     *
     * @return
     *       current value of 'dragonhoardConnection'
     */
    public DragonHoardConnection getDragonHoardConnection() {
        return dragonhoardConnection;
    }
}

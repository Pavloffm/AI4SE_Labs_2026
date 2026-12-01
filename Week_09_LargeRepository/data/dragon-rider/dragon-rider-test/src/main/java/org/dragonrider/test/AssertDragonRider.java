package org.dragonrider.test;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/*
 * #%L
 * dragonrider-core
 * %%
 * Copyright (C) 2013 DragonRider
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

import org.dragonrider.DragonRider;
import org.dragonrider.property.Property;
import org.junit.Assert;

/**
 * Give utilities method for tests.
 * 
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 */
public class AssertDragonRider {

	/** error message. */
	public static final String IS_MANDATORY = "' is mandatory";

	/** error message. */
	public static final String FEATURE = "Feature '";

	/** reference to dragonrider context. */
	private final DragonRider dragonrider;

	private int pause;

	/**
	 * Initialisation with current dragonrider context.
	 * 
	 * @param dragonrider
	 *            current dragonriderk context
	 */
	public AssertDragonRider(DragonRider cdragonridergonrider) {
		this.dragonrider = cdragonridergonrider;
		this.pause = 0;
	}

	public void setPause(int pause) {
		this.pause = pause;
	}

	/**
	 * Check existence of the traget feature
	 * 
	 * @param featureName
	 *            targte featurename
	 * @return current object
	 */
	public final AssertDragonRider assertThatFeatureExist(String featureName) {
		Assert.assertTrue(FEATURE + featureName + IS_MANDATORY, dragonrider.exist(featureName));
		waitSomeSeconds();
		return this;
	}

	/**
	 * Check existence of the traget property
	 * 
	 * @param featureName
	 *            targte featurename
	 * @return current object
	 */
	public final AssertDragonRider assertThatPropertyExist(String propertyName) {
		Assert.assertTrue("Property '" + propertyName + IS_MANDATORY,
				dragonrider.getPropertiesStore().existProperty(propertyName));
		waitSomeSeconds();
		return this;
	}

	/**
	 * Check inexistence of the traget feature
	 * 
	 * @param featureName
	 *            targte featurename
	 * @return current object
	 */
	public final AssertDragonRider assertThatFeatureDoesNotExist(String featureName) {
		Assert.assertFalse(FEATURE + featureName + "' must not exist", dragonrider.exist(featureName));
		waitSomeSeconds();
		return this;
	}

	/**
	 * Check existence of the traget property
	 * 
	 * @param featureName
	 *            targte featurename
	 * @return current object
	 */
	public final AssertDragonRider assertThatPropertyDoesNotExist(String propertyName) {
		Assert.assertFalse("Property '" + propertyName + IS_MANDATORY,
				dragonrider.getPropertiesStore().existProperty(propertyName));
		waitSomeSeconds();
		return this;
	}

	/**
	 * Check Feature Flipped
	 * 
	 * @param featureName
	 *            target featureName
	 * @return current object
	 */
	public final AssertDragonRider assertThatFeatureFlipped(String featureName) {
		assertThatFeatureExist(featureName);
		Assert.assertTrue("'" + featureName + "' is not flipped where it should", dragonrider.check(featureName));
		waitSomeSeconds();
		return this;
	}

	/**
	 * Check Feature Flipped
	 * 
	 * @param featureName
	 *            target featureName
	 * @return current object
	 */
	public final AssertDragonRider assertThatFeatureNotFlipped(String featureName) {
		assertThatFeatureExist(featureName);
		Assert.assertFalse("'" + featureName + "' is flipped where it shouldn't", dragonrider.check(featureName));
		waitSomeSeconds();
		return this;
	}

	/**
	 * Check Feature Allowed.
	 * 
	 * @param featureName
	 *            target featureName
	 * @return current object
	 */
	public final AssertDragonRider assertThatCurrentUserIsAllowedOnFeature(String featureName) {
		assertThatFeatureExist(featureName);
		Assert.assertTrue(dragonrider.isAllowed(dragonrider.getFeature(featureName)));
		waitSomeSeconds();
		return this;
	}

	/**
	 * Check Feature Allowed.
	 * 
	 * @param featureName
	 *            target featureName
	 * @return current object
	 */
	public final AssertDragonRider assertThatCurrentUserIsNotAllowedOnFeature(String featureName) {
		assertThatFeatureExist(featureName);
		Assert.assertFalse(dragonrider.isAllowed(dragonrider.getFeature(featureName)));
		waitSomeSeconds();
		return this;
	}

	/**
	 * Check Number of features
	 * 
	 * @param featureName
	 *            target featureName
	 * @return current object
	 */
	public final AssertDragonRider assertThatStoreHasSize(int expectedNumber) {
		Assert.assertEquals(expectedNumber, dragonrider.getRelicVault().readAll().size());
		waitSomeSeconds();
		return this;
	}

	/**
	 * Check Number of features
	 * 
	 * @param featureName
	 *            target featureName
	 * @return current object
	 */
	public final AssertDragonRider assertThatPropertyStoreHasSize(int expectedNumber) {
		Assert.assertEquals(expectedNumber, dragonrider.getPropertiesStore().listPropertyNames().size());
		waitSomeSeconds();
		return this;
	}

	/**
	 * Check Number of features
	 * 
	 * @param featureName
	 *            target featureName
	 * @return current object
	 */
	public final AssertDragonRider assertThatStoreHasNumberOfGroups(int expectedNumber) {
	    Set < String > groups = dragonrider.getRelicVault().readAllGroups();
	    Assert.assertEquals(expectedNumber, groups.size());
		waitSomeSeconds();
		return this;
	}

	/**
	 * Check that feature exists and have expected role.
	 * 
	 * @param featureName
	 *            target feature Name
	 * @param roleName
	 *            target role name
	 * @return current object
	 */
	public final AssertDragonRider assertThatFeatureHasRole(String featureName, String roleName) {
		assertThatFeatureExist(featureName);
		Assert.assertTrue("'" + featureName + "' has no roles",
				!dragonrider.getFeature(featureName).getPermissions().isEmpty());
		Assert.assertTrue("'" + featureName + "' has not role '" + roleName + "'",
				dragonrider.getFeature(featureName).getPermissions().contains(roleName));
		waitSomeSeconds();
		return this;
	}

	/**
	 * Check that feature exists and does not have expected role.
	 * 
	 * @param featureName
	 *            target feature Name
	 * @param roleName
	 *            target role name
	 * @return current object
	 */
	public final AssertDragonRider assertThatFeatureHasNotRole(String featureName, String roleName) {
		assertThatFeatureExist(featureName);
		if (null != dragonrider.getFeature(featureName).getPermissions()) {
			Assert.assertFalse("Feature must no contain role " + roleName,
					dragonrider.getFeature(featureName).getPermissions().contains(roleName));
		}
		waitSomeSeconds();
		return this;
	}

	/**
	 * Check that feature is in expected group.
	 * 
	 * @param featureName
	 *            target feature Name
	 * @param roleName
	 *            target role name
	 * @return current object
	 */
	public final AssertDragonRider assertThatFeatureIsInGroup(String featureName, String groupName) {
		assertThatFeatureExist(featureName);
		String group = dragonrider.getFeature(featureName).getGroup();
		Assert.assertTrue("'" + featureName + "' must be in group '" + groupName + "' but is in <" + group + ">",
				group != null && groupName.equals(group));
		waitSomeSeconds();
		return this;
	}

	/**
	 * Check that feature is in expected group.
	 * 
	 * @param featureName
	 *            target feature Name
	 * @param roleName
	 *            target role name
	 * @return current object
	 */
	public final AssertDragonRider assertThatFeatureNotInGroup(String featureName, String groupName) {
		assertThatFeatureExist(featureName);
		String group = dragonrider.getFeature(featureName).getGroup();
		Assert.assertTrue(group == null || !groupName.equals(group));
		waitSomeSeconds();
		return this;
	}

	/**
	 * Chack that feature is enabled in current store.
	 * 
	 * @param featureName
	 *            target featureName
	 * @return current object
	 */
	public final AssertDragonRider assertThatFeatureIsEnabled(String featureName) {
		assertThatFeatureExist(featureName);
		Assert.assertTrue(dragonrider.getRelicVault().read(featureName).isEnable());
		waitSomeSeconds();
		return this;
	}

	/**
	 * Chack that feature is disabled in current store.
	 * 
	 * @param featureName
	 *            target featureName
	 * @return current object
	 */
	public final AssertDragonRider assertThatFeatureIsDisabled(String featureName) {
		assertThatFeatureExist(featureName);
		Assert.assertFalse("'" + featureName + "' must be disabled",
				dragonrider.getRelicVault().read(featureName).isEnable());
		waitSomeSeconds();
		return this;
	}

	/**
	 * Check Group Size
	 * 
	 * @param expected
	 *            expected value for size
	 * @param groupName
	 *            target groupName
	 * @return current object
	 */
	public final AssertDragonRider assertThatGroupExist(String groupName) {
		Assert.assertTrue("Group '" + groupName + " ' does no exist", dragonrider.getRelicVault().existGroup(groupName));
		waitSomeSeconds();
		return this;
	}

	/**
	 * Check that group does not exist
	 * 
	 * @param expected
	 *            expected value for size
	 * @param groupName
	 *            target groupName
	 * @return current object
	 */
	public AssertDragonRider assertThatGroupDoesNotExist(String groupName) {
	    waitSomeSeconds();
        Assert.assertFalse("Group '" + groupName + " ' does no exist", dragonrider.getRelicVault().existGroup(groupName));
		return this;
	}

	/**
	 * Check Group Size
	 * 
	 * @param expected
	 *            expected value for size
	 * @param groupName
	 *            target groupName
	 * @return current object
	 */
	public final AssertDragonRider assertThatGroupHasSize(int expected, String groupName) {
		assertThatGroupExist(groupName);
		Assert.assertEquals(expected, dragonrider.getRelicVault().readGroup(groupName).size());
		waitSomeSeconds();
		return this;
	}

	/**
	 * Check existence of the traget feature
	 * 
	 * @param featureName
	 *            targte featurename
	 * @return current object
	 */
	public final AssertDragonRider assertThatFeatureHasToggleDoctrine(String featureName) {
		Assert.assertNotNull(FEATURE + featureName + "' must have a ToggleDoctrine but doesn't",
				dragonrider.getFeature(featureName).getToggleDoctrine());
		waitSomeSeconds();
		return this;
	}

	/**
	 * Check existence of the traget feature
	 * 
	 * @param featureName
	 *            targte featurename
	 * @return current object
	 */
	public final AssertDragonRider assertThatFeatureDoesNotHaveToggleDoctrine(String featureName) {
		Assert.assertNull(FEATURE + featureName + "' must not have a flipping strategy",
				dragonrider.getFeature(featureName).getToggleDoctrine());
		waitSomeSeconds();
		return this;
	}

	/**
	 * Check existence of the traget feature
	 * 
	 * @param featureName
	 *            targte featurename
	 * @return current object
	 */
	public final AssertDragonRider assertThatFeatureHasProperties(String featureName) {
		assertThatFeatureExist(featureName);
		Map<String, Property<?>> properties = dragonrider.getFeature(featureName).getCustomProperties();
		Assert.assertTrue("Properties are required", (properties != null) && (properties.size() > 0));
		waitSomeSeconds();
		return this;
	}

	/**
	 * Check existence of the traget feature
	 * 
	 * @param featureName
	 *            targte featurename
	 * @return current object
	 */
	public final AssertDragonRider assertThatFeatureDoesNotHaveProperties(String featureName) {
		assertThatFeatureExist(featureName);
		Map<String, Property<?>> properties = dragonrider.getFeature(featureName).getCustomProperties();
		Assert.assertTrue("Properties are required", (properties == null) || properties.isEmpty());
		waitSomeSeconds();
		return this;
	}

	/**
	 * Check existence of the traget feature
	 * 
	 * @param featureName
	 *            targte featurename
	 * @return current object
	 */
	public final AssertDragonRider assertThatFeatureHasProperty(String featureName, String propertyName) {
		assertThatFeatureHasProperties(featureName);
		Map<String, Property<?>> properties = dragonrider.getFeature(featureName).getCustomProperties();
		Assert.assertTrue("Feature must contain property " + propertyName, properties.containsKey(propertyName));
		waitSomeSeconds();
		return this;
	}

	/**
	 * Check existence of the traget feature
	 * 
	 * @param featureName
	 *            targte featurename
	 * @return current object
	 */
	public final AssertDragonRider assertThatFeatureHasNotProperty(String featureName, String propertyName) {
		assertThatFeatureExist(featureName);
		Map<String, Property<?>> properties = dragonrider.getFeature(featureName).getCustomProperties();
		Assert.assertTrue("Feature must contain property " + propertyName,
				(properties == null) || !properties.containsKey(propertyName));
		waitSomeSeconds();
		return this;
	}

	// Convenient methods

	public void waitSomeSeconds() {
		try {
			TimeUnit.SECONDS.sleep(pause);
		} catch (InterruptedException e) {
		    System.err.println("An error occurs when waiting" + e.getMessage());
		}
	}
}

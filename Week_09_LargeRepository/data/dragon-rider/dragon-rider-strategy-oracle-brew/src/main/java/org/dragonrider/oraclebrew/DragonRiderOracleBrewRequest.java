package org.dragonrider.oraclebrew;

/*
 * #%L
 * dragonrider-strategy-oraclebrew
 * %%
 * Copyright (C) 2013 - 2015 DRAGONRIDER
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
import org.dragonrider.core.ToggleContext;

/**
 * Wrapper Bean for dragonrider context {@link ToggleContext} to be used as OracleBrew Fact.
 * 
 * @author Cedrick Lunven (@clunven)</a>
 */
public class DragonRiderOracleBrewRequest {
    
    /** Current feature on which apply the strategy. */
    private String featureName = "";
    
    /** Reference to feature store. */
    private RelicVault relicvault;
    
    /** DRAGONRIDER context to send facts into oraclebrew session. */
    private ToggleContext executionContext;
    
    /** Target result, expected to be updated by rule files. */
    private boolean toggled = false;
    
    /** Avoid loop and several evaluation. */
    private boolean evaluated = false;
    
    /**
     * Parameter of the execute method.
     *
     * @param featName
     *      feature name
     * @param store
     *      target store
     * @param ctx
     *      current contexte
     */
    public DragonRiderOracleBrewRequest(String featName, RelicVault store, ToggleContext ctx) {
        this.featureName = featName;
        this.relicvault = store;
        this.executionContext = ctx;
    }

    /**
     * Getter accessor for attribute 'featureName'.
     *
     * @return
     *       current value of 'featureName'
     */
    public String getFeatureName() {
        return featureName;
    }

    /**
     * Setter accessor for attribute 'featureName'.
     * @param featureName
     * 		new value for 'featureName '
     */
    public void setFeatureName(String featureName) {
        this.featureName = featureName;
    }

    /**
     * Getter accessor for attribute 'relicvault'.
     *
     * @return
     *       current value of 'relicvault'
     */
    public RelicVault getRelicVault() {
        return relicvault;
    }

    /**
     * Setter accessor for attribute 'relicvault'.
     * @param relicvault
     * 		new value for 'relicvault '
     */
    public void setRelicVault(RelicVault relicvault) {
        this.relicvault = relicvault;
    }

    /**
     * Getter accessor for attribute 'executionContext'.
     *
     * @return
     *       current value of 'executionContext'
     */
    public ToggleContext getExecutionContext() {
        return executionContext;
    }

    /**
     * Setter accessor for attribute 'executionContext'.
     * @param executionContext
     * 		new value for 'executionContext '
     */
    public void setExecutionContext(ToggleContext executionContext) {
        this.executionContext = executionContext;
    }

    /**
     * Getter accessor for attribute 'toggle'.
     *
     * @return
     *       current value of 'toggle'
     */
    public boolean isToggled() {
        return toggled;
    }

    /**
     * Setter accessor for attribute 'toggle'.
     * @param toggle
     * 		new value for 'toggle '
     */
    public void setToggled(boolean toggle) {
        this.toggled = toggle;
    }

    /**
     * Getter accessor for attribute 'evaluated'.
     *
     * @return
     *       current value of 'evaluated'
     */
    public boolean isEvaluated() {
        return evaluated;
    }

    /**
     * Setter accessor for attribute 'evaluated'.
     * @param evaluated
     * 		new value for 'evaluated '
     */
    public void setEvaluated(boolean evaluated) {
        this.evaluated = evaluated;
    }
    
}

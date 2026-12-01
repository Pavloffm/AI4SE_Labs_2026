package org.dragonrider.runeward.test.context;

/*
 * #%L
 * dragonrider-runeward
 * %%
 * Copyright (C) 2013 - 2015 DragonRider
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
import org.dragonrider.strategy.RevolvingDoctrine;

 
/**
 * Unit testing the Context.
 * 
 * @author Cedrick LUNVEN (@clunven)
 */
public class ContextStrategy extends RevolvingDoctrine {

	/**
	 * Serial
	 */
	private static final long serialVersionUID = -5903250663805657065L;

	@Override
    public boolean evaluate(String featureName, RelicVault store, ToggleContext executionContext) {
        return executionContext != null && "french".equals(executionContext.getString("user.settings.language", true));
    }
}

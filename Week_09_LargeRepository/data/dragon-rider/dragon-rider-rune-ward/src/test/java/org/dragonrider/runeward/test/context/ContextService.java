package org.dragonrider.runeward.test.context;

import org.dragonrider.runeward.ContextLocation;
import org.dragonrider.runeward.Flip;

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


import org.dragonrider.core.ToggleContext;

public interface ContextService {
    
    @Flip(name = "context-french", alterBean = "context.french",
            toggledoctrine = ContextStrategy.class, 
            contextLocation = ContextLocation.DRAGONRIDER)
    String sayHelloWithThreadLocal(String name);

    @Flip(name = "context-french", alterBean = "context.french",
            toggledoctrine = ContextStrategy.class, 
            contextLocation = ContextLocation.PARAMETER)
    String sayHelloWithParameter(String name, ToggleContext context);
}

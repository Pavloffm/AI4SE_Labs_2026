package org.dragonrider.runeward.test.noannotation;

import org.dragonrider.runeward.Flip;

/*
 * #%L
 * dragonrider-runeward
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

public interface GreetingService2 {

	@Flip(name = "language-french", alterBean = "greeting.noannotation.french")
	String sayHello(String name);

	@Flip(name = "language-french", alterClazz = GreetingServiceFrenchImpl2.class)
	String sayHelloWithClass(String name);
	
	@Flip(name = "language-german", alterClazz = GreetingServiceGermanImpl.class)
    String sayHallow(String name);
	
}
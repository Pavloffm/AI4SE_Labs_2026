package org.dragonrider.test.audit;

/*
 * #%L
 * dragonrider-core
 * %%
 * Copyright (C) 2013 - 2016 DRAGONRIDER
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

import org.dragonrider.audit.repository.EventRepository;
import org.dragonrider.audit.repository.InMemoryEventRepository;

/**
 * Test for publisher and InMemory Event repository.
 * 
 * @author Cedrick Lunven (@clunven)
 */
public class InMemoryEventRepositoryTest extends AbstractEventRepositoryTest {
    
    /** {@inheritDoc} */
    @Override
    protected EventRepository initRepository() {
        return new InMemoryEventRepository(60);
    }
    
}

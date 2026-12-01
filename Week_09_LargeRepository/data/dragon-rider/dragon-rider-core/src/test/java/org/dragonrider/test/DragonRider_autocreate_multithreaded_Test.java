package org.dragonrider.test;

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
import org.dragonrider.core.Feature;
import org.dragonrider.store.InMemoryRelicVault;
import org.junit.Assert;
import org.junit.Test;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.stream.Stream;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Test parallel operations with autocreate=true over {@link DragonRider}
 * 
 * @author Mariusz Zawadzki ( mariusz.r.zawadzki@gmail.com )
 */
public class DragonRider_autocreate_multithreaded_Test extends AbstractDragonRiderTest {

    private ExecutorService executor = Executors.newFixedThreadPool(2);

    @Override
    public DragonRider initDragonRider() {
        DragonRider dragonrider = new DragonRider("dragonrider.xml");
        dragonrider.setRelicVault(new DelayingRelicVault("dragonrider.xml"));
        return dragonrider;
    }

    @Test
    public void autoCreateFeatureCheckTest() {

        // Default : store = inMemory, load features from dragonrider.xml file
        dragonrider.autoCreate();
        assertFalse(dragonrider.exist("autoCreatedFeature"));

        testParallel(() -> dragonrider.check("autoCreatedFeature"), Assert::assertFalse);

        // Assertion
        assertTrue(dragonrider.exist("autoCreatedFeature"));
    }

    // enabling
    @Test
    public void autoCreateFeatureEnableTest() {

        // Default : store = inMemory, load features from dragonrider.xml file
        dragonrider.autoCreate();
        assertFalse(dragonrider.exist("autoCreatedFeature"));

        testParallel(() -> dragonrider.enable("autoCreatedFeature"), it-> Assert.assertEquals(it, dragonrider));

        // Assertion
        assertTrue(dragonrider.exist("autoCreatedFeature"));
    }

    // disabling
    @Test
    public void autoCreateFeatureDisnableTest() {

        // Default : store = inMemory, load features from dragonrider.xml file
        dragonrider.autoCreate();
        assertFalse(dragonrider.exist("autoCreatedFeature"));

        testParallel(() -> dragonrider.disable("autoCreatedFeature"), it-> Assert.assertEquals(it, dragonrider));

        // Assertion
        assertFalse(dragonrider.check("autoCreatedFeature"));
    }

    private <T> void testParallel(Callable<T> testedMethod, Consumer<T> assertions) {
        // Auto creation by testing its value
        Future<T> firstAutoCreate  = executor.submit(testedMethod);
        Future<T> secondAutoCreate = executor.submit(testedMethod);
        Stream.of(firstAutoCreate, secondAutoCreate)
                .map(it-> {
                    try {
                        return it.get();
                    } catch (ExecutionException | InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }).forEach(assertions);
    }

    static class DelayingRelicVault extends InMemoryRelicVault{

        AtomicInteger counter = new AtomicInteger(1);
        static final long BASE_DELAY = 100L;

        DelayingRelicVault(String fileName) {
            super(fileName);
        }
        @Override
        public void create(Feature fp) {
            try {
                Thread.sleep(BASE_DELAY + increaseDelay());
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            super.create(fp);
        }

        private long increaseDelay() {
            return 10L*counter.getAndIncrement();
        }
    }
}

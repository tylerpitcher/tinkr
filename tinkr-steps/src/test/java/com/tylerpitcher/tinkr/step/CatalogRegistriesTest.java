/*
 * Copyright 2026
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tylerpitcher.tinkr.step;

import com.tylerpitcher.tinkr.engine.sdk.PackageManager;
import com.tylerpitcher.tinkr.engine.sdk.ModifiableStepRegistry;
import com.tylerpitcher.tinkr.step.build.BuildStep;
import com.tylerpitcher.tinkr.step.log.LogStep;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for {@link CatalogRegistries}.
 */
class CatalogRegistriesTest {

    @Test
    void shouldReturnEmptyRegistry() {
        ModifiableStepRegistry registry = CatalogRegistries.empty();

        assertNotNull(registry);
        assertInstanceOf(InMemoryStepRegistry.class, registry);
        assertTrue(registry.isEmpty());
    }

    @Test
    void shouldReturnRegistryWithLoadedSteps() {
        ModifiableStepRegistry registry = CatalogRegistries.loaded();

        assertNotNull(registry);
        assertInstanceOf(InMemoryStepRegistry.class, registry);
        assertFalse(registry.isEmpty());

        assertInstanceOf(
                LogStep.class,
                registry.find(LogStep.IDENTITY, PackageManager.NONE)
        );

        assertInstanceOf(
                BuildStep.class,
                registry.find(BuildStep.IDENTITY, PackageManager.MAVEN)
        );

        assertInstanceOf(
                BuildStep.class,
                registry.find(BuildStep.IDENTITY, PackageManager.MAVEN)
        );
    }
}

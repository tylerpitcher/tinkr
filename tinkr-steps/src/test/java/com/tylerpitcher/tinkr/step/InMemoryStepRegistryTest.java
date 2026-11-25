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

import com.tylerpitcher.tinkr.engine.sdk.ModifiableStepRegistry;
import com.tylerpitcher.tinkr.engine.sdk.Step;
import com.tylerpitcher.tinkr.engine.sdk.StepProvider;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for {@link InMemoryStepRegistry}.
 */
class InMemoryStepRegistryTest {

    private static final String IDENTITY = "example";

    private final InMemoryStepRegistry registry = new InMemoryStepRegistry();

    @Test
    void shouldBeEmptyWhenInitialized() {
        assertTrue(registry.isEmpty());
    }

    @Test
    void shouldNotBeEmptyWhenProviderIsAdded() {
        registry.addProvider(IDENTITY, _ -> null);

        assertFalse(registry.isEmpty());
    }

    @Test
    void shouldFindRegisteredProvider() {
        Step<?> expected = new MockStep();
        StepProvider provider = _ -> expected;

        registry.addProvider(IDENTITY, provider);

        assertSame(expected, registry.find(IDENTITY, null));
    }

    @Test
    void shouldThrowExceptionWhenFindingUnknownIdentity() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> registry.find(IDENTITY, null)
        );

        assertEquals("Unknown step identity of " + IDENTITY, exception.getMessage());
    }

    @Test
    void shouldReturnSameRegistryWhenAddingProvider() {
        ModifiableStepRegistry result = registry.addProvider(
                IDENTITY,
                _ -> null
        );

        assertSame(registry, result);
    }

    @Test
    void shouldOverwriteExistingProvider() {
        Step<?> expected = new MockStep();

        registry.addProvider(IDENTITY, _ -> null);
        registry.addProvider(IDENTITY, _ -> expected);

        assertSame(expected, registry.find(IDENTITY, null));
    }

    @Test
    void shouldReturnSameRegistryWhenRemovingProvider() {
        ModifiableStepRegistry result = registry.removeProvider(IDENTITY);

        assertSame(registry, result);
    }

    @Test
    void shouldRemoveExistingProvider() {
        registry.addProvider(IDENTITY, _ -> null);

        registry.removeProvider(IDENTITY);

        assertTrue(registry.isEmpty());
        assertThrows(
                IllegalArgumentException.class,
                () -> registry.find(IDENTITY, null)
        );
    }

    @Test
    void shouldRemainEmptyWhenRemovingUnknownProvider() {
        registry.removeProvider(IDENTITY);

        assertTrue(registry.isEmpty());
    }

    @Test
    void shouldThrowExceptionWhenAddingProviderWithNullIdentity() {
        assertThrows(
                IllegalArgumentException.class,
                () -> registry.addProvider(null, _ -> null)
        );
    }

    @Test
    void shouldThrowExceptionWhenAddingProviderWithBlankIdentity() {
        assertThrows(
                IllegalArgumentException.class,
                () -> registry.addProvider(" ", _ -> null)
        );
    }

    @Test
    void shouldThrowExceptionWhenAddingNullProvider() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> registry.addProvider(IDENTITY, null)
        );

        assertEquals("Step provider cannot be null", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenRemovingProviderWithNullIdentity() {
        assertThrows(
                IllegalArgumentException.class,
                () -> registry.removeProvider(null)
        );
    }

    @Test
    void shouldThrowExceptionWhenRemovingProviderWithBlankIdentity() {
        assertThrows(
                IllegalArgumentException.class,
                () -> registry.removeProvider(" ")
        );
    }

    /**
     * Test implementation of {@link Step} with no run logic.
     */
    private static class MockStep implements Step<Object> {
        @Override
        public Class<Object> optionsType() {
            return Object.class;
        }

        @Override
        public void run(Object options) {
        }
    }
}

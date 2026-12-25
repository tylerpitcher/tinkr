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

import com.tylerpitcher.tinkr.engine.step.StepProvider;
import com.tylerpitcher.tinkr.engine.step.StepRegistry;

/**
 * A modifiable registry of steps within the Tinkr framework.
 *
 * <p>Extends {@link StepRegistry} with operations for registering and removing
 * step providers.</p>
 *
 * @see StepRegistry
 * @see StepProvider
 */
public interface ModifiableStepRegistry extends StepRegistry {

    /**
     * Registers a provider for the specified step identity.
     *
     * @param identity the identity under which the provider is registered
     * @param provider the provider used to supply the step
     * @return this registry
     */
    ModifiableStepRegistry addProvider(String identity, StepProvider provider);

    /**
     * Removes the provider registered under the specified step identity.
     *
     * @param identity the identity of the provider to remove
     * @return this registry
     */
    ModifiableStepRegistry removeProvider(String identity);

    /**
     * Determines whether this registry contains any registered providers.
     *
     * @return {@code true} if the registry contains no providers; {@code false} otherwise
     */
    boolean isEmpty();

}

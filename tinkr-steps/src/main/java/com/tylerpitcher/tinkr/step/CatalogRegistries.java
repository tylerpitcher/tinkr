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
import com.tylerpitcher.tinkr.step.build.BuildStep;
import com.tylerpitcher.tinkr.step.log.LogStep;
import com.tylerpitcher.tinkr.step.version.VersionStep;

/**
 * Provides factory methods for creating provided step registries within the Tinkr catalog.
 *
 * <p>Supports creating empty registries or registries pre-populated with
 * built-in step providers.</p>
 *
 * @see ModifiableStepRegistry
 * @see com.tylerpitcher.tinkr.engine.sdk.StepProvider
 */
public final class CatalogRegistries {

    private CatalogRegistries() {
    }

    /**
     * Creates an empty, modifiable step registry.
     *
     * @return a new empty step registry
     */
    public static ModifiableStepRegistry empty() {
        return new InMemoryStepRegistry();
    }

    /**
     * Creates a modifiable step registry populated with built-in step providers.
     *
     * @return a new step registry containing the providers for the built-in steps
     * @see LogStep
     * @see BuildStep
     */
    public static ModifiableStepRegistry loaded() {
        return new InMemoryStepRegistry()
                .addProvider(LogStep.IDENTITY, _ -> LogStep.create())
                .addProvider(BuildStep.IDENTITY, BuildStep::create)
                .addProvider(VersionStep.IDENTITY, VersionStep::create);
    }
}

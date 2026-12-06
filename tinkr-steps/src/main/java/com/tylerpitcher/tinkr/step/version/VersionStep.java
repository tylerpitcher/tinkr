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
package com.tylerpitcher.tinkr.step.version;

import com.tylerpitcher.tinkr.engine.sdk.PackageManager;
import com.tylerpitcher.tinkr.engine.sdk.Step;

/**
 * Defines a step that determines the version of a project.
 *
 * <p>Provides a factory method and options contract for configuring versioning.</p>
 *
 * @see Step
 * @see PackageManager
 */
public sealed interface VersionStep extends Step<VersionStep.Options>
        permits AbstractVersionStep, CompositeVersionStep {

    /**
     * The registered identity of the version step.
     */
    String IDENTITY = "version";

    @Override
    default Class<Options> optionsType() {
        return Options.class;
    }

    /**
     * Creates a version step.
     *
     * @param packageManager the package manager used to run the version
     * @return a new version step
     */
    static VersionStep create(PackageManager packageManager) {
        return new CompositeVersionStep(packageManager);
    }

    /**
     * Defines the options required to run a version step.
     */
    interface Options {

        /**
         * Returns the explicitly specified project version.
         *
         * @return the specified version, or {@code null}
         */
        String version();

        /**
         * Creates a builder for configuring version step options.
         *
         * @return a new options builder
         */
        static OptionsBuilder builder() {
            return new DefaultOptionsBuilder();
        }
    }

    /**
     * Builds the options required to run a version step.
     */
    interface OptionsBuilder {

        /**
         * Sets the project version to use.
         *
         * @param version the version to use
         * @return this builder
         */
        OptionsBuilder withVersion(String version);

        /**
         * Builds the configured version step options.
         *
         * @return the configured options
         */
        Options build();
    }
}

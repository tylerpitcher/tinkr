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
package com.tylerpitcher.tinkr.step.build;

import com.tylerpitcher.tinkr.engine.sdk.PackageManager;
import com.tylerpitcher.tinkr.engine.sdk.Step;

import java.util.List;

/**
 * Defines a step that runs a project build using a supported package manager.
 *
 * <p>Provides a factory method and options contract for configuring build
 * operations, including publishing, profiles, and package manager arguments.</p>
 *
 * @see Step
 * @see PackageManager
 */
public sealed interface BuildStep extends Step<BuildStep.Options>
        permits CommandBuildStep, CompositeBuildStep {

    /**
     * The registered identity of the build step.
     */
    String IDENTITY = "build";

    @Override
    default Class<Options> optionsType() {
        return Options.class;
    }

    /**
     * Creates a build step for the specified package manager.
     *
     * @param packageManager the package manager used to run the build
     * @return a new build step
     */
    static BuildStep create(PackageManager packageManager) {
        return new CompositeBuildStep(packageManager);
    }

    /**
     * Defines the options required to run a build step.
     */
    interface Options {

        /**
         * Indicates whether the build should publish its artifacts.
         *
         * @return {@code true} if artifacts should be published or {@code false} otherwise
         */
        boolean publish();

        /**
         * Returns the build profiles to activate.
         *
         * @return the build profiles
         */
        List<String> profiles();

        /**
         * Returns the additional property arguments supplied to the build.
         *
         * @return the property arguments
         */
        List<String> propertyArgs();

        /**
         * Returns the additional arguments supplied directly to the package manager.
         *
         * @return the package manager arguments
         */
        List<String> packageManagerArgs();

        /**
         * Creates a builder for configuring build step options.
         *
         * @return a new options builder
         */
        static OptionsBuilder builder() {
            return new DefaultOptionsBuilder();
        }
    }

    /**
     * Builds the options required to run a build step.
     */
    interface OptionsBuilder {

        /**
         * Sets whether the build should publish its artifacts.
         *
         * @param publish {@code true} to publish artifacts or {@code false} otherwise
         * @return this builder
         */
        OptionsBuilder withPublish(boolean publish);

        /**
         * Sets the build profiles to activate.
         *
         * @param profiles the build profiles
         * @return this builder
         */
        OptionsBuilder withProfiles(List<String> profiles);

        /**
         * Sets the additional property arguments supplied to the build.
         *
         * @param propertyArgs the property arguments
         * @return this builder
         */
        OptionsBuilder withPropertyArgs(List<String> propertyArgs);

        /**
         * Sets the additional arguments supplied directly to the package manager.
         *
         * @param packageManagerArgs the package manager arguments
         * @return this builder
         */
        OptionsBuilder withPackageManagerArgs(List<String> packageManagerArgs);

        /**
         * Builds the configured build step options.
         *
         * @return the configured options
         */
        Options build();
    }
}

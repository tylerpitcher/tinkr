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
import com.tylerpitcher.tinkr.step.process.ProcessCommandStep;

import java.util.ArrayList;
import java.util.List;

/**
 * npm-specific implementation of {@link ProcessCommandStep}.
 *
 * <p>Constructs npm commands using the configured build options, including
 * build profiles, package manager arguments, and publishing.</p>
 */
final class NpmBuildStep extends ProcessCommandStep<BuildStep.Options>
        implements BuildStep {

    private static final String BASE_SCRIPT_KEY = "tinkr-build";

    @Override
    protected String buildCommand(BuildStep.Options options) {
        List<String> profiles = options.profiles();
        if (profiles.size() > 1) {
            throw new IllegalArgumentException(
                    "Cannot support multiple build profiles for " + PackageManager.NPM);
        }

        List<String> command = new ArrayList<>(List.of(
                "npm",
                "run",
                profiles.isEmpty()
                        ? BASE_SCRIPT_KEY
                        : BASE_SCRIPT_KEY + ":" + profiles.getFirst()
        ));

        addPackageManagerArgs(command, options);

        List<String> propertyArgs = options.propertyArgs();
        if (propertyArgs != null && !propertyArgs.isEmpty()) {
            command.add("--");
            for (String propertyArg : propertyArgs) {
                command.add("--" + propertyArg);
            }
        }

        if (options.publish()) {
            command.addAll(List.of("&&", "npm", "run", "publish"));
        }

        return String.join(" ", command);
    }
}

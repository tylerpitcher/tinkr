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

import com.tylerpitcher.tinkr.step.process.ProcessCommandStep;

import java.util.ArrayList;
import java.util.List;

/**
 * Maven-specific implementation of {@link ProcessCommandStep}.
 *
 * <p>Constructs Maven commands based on the configured build options.</p>
 */
final class MavenBuildStep extends ProcessCommandStep<BuildStep.Options>
        implements BuildStep {

    @Override
    protected String buildCommand(BuildStep.Options options) {
        List<String> command = new ArrayList<>(List.of("mvn",
                options.publish() ? "deploy" : "verify"));

        List<String> profiles = options.profiles();
        if (profiles != null && !profiles.isEmpty()) {
            command.add("-P" + String.join(",", options.profiles()));
        }

        List<String> propertyArgs = options.propertyArgs();
        if (propertyArgs != null && !propertyArgs.isEmpty()) {
            for (String arg : propertyArgs) {
                command.add("-D" + arg);
            }
        }

        addPackageManagerArgs(command, options);

        return String.join(" ", command);
    }
}

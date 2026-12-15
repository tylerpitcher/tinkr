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
package com.tylerpitcher.tinkr.cli.run.build;

import com.tylerpitcher.tinkr.step.build.BuildStep;
import picocli.CommandLine.Option;

import java.util.List;

/**
 * Picocli mixin providing options for configuring the build step.
 */
final class BuildMixin implements BuildStep.Options {

    @Option(
            names = {"-u", "--publish"},
            description = "Whether to publish the build artifacts.",
            defaultValue = "true"
    )
    private boolean publish;

    @Option(
            names = {"-p", "--profiles"},
            description = "The build profiles to activate."
    )
    private List<String> profiles;

    @Option(
            names = {"-d", "--property"},
            description = "Additional build property arguments."
    )
    private List<String> propertyArgs;

    @Option(
            names = {"-a", "--package-manager-args"},
            description = "Additional arguments to pass directly to the package manager."
    )
    private List<String> packageManagerArgs;

    @Override
    public boolean publish() {
        return publish;
    }

    @Override
    public List<String> profiles() {
        return profiles;
    }

    @Override
    public List<String> propertyArgs() {
        return propertyArgs;
    }

    @Override
    public List<String> packageManagerArgs() {
        return packageManagerArgs;
    }
}

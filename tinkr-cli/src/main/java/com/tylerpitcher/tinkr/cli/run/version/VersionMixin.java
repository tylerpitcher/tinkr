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
package com.tylerpitcher.tinkr.cli.run.version;

import com.tylerpitcher.tinkr.step.version.VersionStep;
import picocli.CommandLine.Option;

/**
 * Picocli mixin providing options for configuring the version step.
 */
final class VersionMixin implements VersionStep.Options {

    @Option(
            names = {"-v", "--project-version"},
            description = "The project version to set.",
            required = true
    )
    private String version;

    @Override
    public String version() {
        return version;
    }
}

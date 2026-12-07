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
package com.tylerpitcher.tinkr.cli.run;

import com.tylerpitcher.tinkr.engine.sdk.PackageManager;
import picocli.CommandLine.Option;

/**
 * Picocli mixin providing options for configuring the package manager.
 */
public final class PackageManagerMixin {

    /**
     * Package manager used to execute project operations.
     */
    @Option(
            names = {"-m", "--package-manager"},
            description = "Package manager of the project. Values: ${COMPLETION-CANDIDATES}",
            defaultValue = "NONE",
            required = true
    )
    public PackageManager packageManager;

    /**
     * Creates the package manager options mixin.
     */
    public PackageManagerMixin() {
    }
}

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

import com.tylerpitcher.tinkr.step.process.ProcessCommandStep;

/**
 * Base implementation for version steps.
 *
 * <p>Provides common version resolution and validation for concrete
 * build-tool implementations.
 */
abstract non-sealed class AbstractVersionStep extends ProcessCommandStep<VersionStep.Options>
        implements VersionStep {

    String resolveVersion(VersionStep.Options options) {
        log.info("Resolving version from options");
        String version = options.version();
        VersionValidator.validate(version);
        return version;
    }
}

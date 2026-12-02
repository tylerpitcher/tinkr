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

/**
 * Composite implementation of {@link VersionStep} that delegates version operations
 * to a package manager-specific step.
 *
 * <p>Resolves the appropriate version step based on the configured package manager.</p>
 */
final class CompositeVersionStep implements VersionStep {

    private final PackageManager packageManager;

    CompositeVersionStep(PackageManager packageManager) {
        this.packageManager = packageManager;
    }

    @Override
    public void run(Options options) {
        resolveStep().run(options);
    }

    VersionStep resolveStep() {
        if (packageManager == null) {
            throw new UnsupportedOperationException("Cannot resolve build step without a package manager");
        }

        return switch (packageManager) {
            case MAVEN -> new MavenVersionStep();
            case NPM -> new NpmVersionStep();
            default -> throw new UnsupportedOperationException(packageManager + " is not supported");
        };
    }
}

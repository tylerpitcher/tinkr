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
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Unit tests for {@link CompositeBuildStep}.
 */
class CompositeBuildStepTest {

    @Test
    void shouldResolveMavenBuildStep() {
        CompositeBuildStep composite = new CompositeBuildStep(PackageManager.MAVEN);

        assertInstanceOf(MavenBuildStep.class, composite.resolveStep());
    }

    @Test
    void shouldResolveNpmBuildStep() {
        CompositeBuildStep composite = new CompositeBuildStep(PackageManager.NPM);

        assertInstanceOf(NpmBuildStep.class, composite.resolveStep());
    }

    @Test
    void shouldThrowExceptionForNullPackageManager() {
        CompositeBuildStep composite = new CompositeBuildStep(null);

        assertThrows(
                UnsupportedOperationException.class,
                composite::resolveStep
        );
    }

    @Test
    void shouldThrowExceptionForUnsupportedPackageManager() {
        CompositeBuildStep composite = new CompositeBuildStep(PackageManager.NONE);

        assertThrows(
                UnsupportedOperationException.class,
                composite::resolveStep
        );
    }
}

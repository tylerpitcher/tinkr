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

import java.util.List;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Unit tests for {@link NpmBuildStep}.
 */
class NpmBuildStepTest {

    private final NpmBuildStep step = new NpmBuildStep();

    @Test
    void shouldBuildBaseScriptCommand() {
        BuildStep.Options options = new DefaultOptions(
                true, List.of(), List.of(), List.of()
        );

        assertEquals(
                List.of("npm", "run", "tinkr-build", "&&", "npm", "run", "publish"),
                step.buildCommand(options)
        );
    }

    @Test
    void shouldBuildProfileScriptCommand() {
        BuildStep.Options options = new DefaultOptions(
                false, List.of("dev"), List.of(), List.of()
        );

        assertEquals(
                List.of("npm", "run", "tinkr-build:dev"),
                step.buildCommand(options)
        );
    }

    @Test
    void shouldIncludePackageManagerArgs() {
        BuildStep.Options options = new DefaultOptions(
                false, List.of(), List.of(), List.of("--silent", "--offline")
        );

        assertEquals(
                List.of("npm", "run", "tinkr-build", "--silent", "--offline"),
                step.buildCommand(options)
        );
    }

    @Test
    void shouldIncludePropertyArgs() {
        BuildStep.Options options = new DefaultOptions(
                false, List.of(), List.of("skip-tests", "production"), List.of()
        );

        assertEquals(
                List.of("npm", "run", "tinkr-build", "--", "--skip-tests", "--production"),
                step.buildCommand(options)
        );
    }

    @Test
    void shouldIncludeAllConfiguredOptions() {
        BuildStep.Options options = new DefaultOptions(
                true,
                List.of("dev"),
                List.of("skip-tests", "verbose"),
                List.of("--silent")
        );

        assertEquals(
                List.of(
                        "npm", "run", "tinkr-build:dev",
                        "--silent", "--", "--skip-tests", "--verbose",
                        "&&", "npm", "run", "publish"
                ),
                step.buildCommand(options)
        );
    }

    @Test
    void shouldBuildPublishCommandWhenPublishing() {
        BuildStep.Options options = new DefaultOptions(
                true, List.of(), List.of(), List.of()
        );

        assertEquals(
                List.of("npm", "run", "tinkr-build", "&&", "npm", "run", "publish"),
                step.buildCommand(options)
        );
    }

    @Test
    void shouldNotBuildPublishCommandWhenNotPublishing() {
        BuildStep.Options options = new DefaultOptions(
                false, List.of(), List.of(), List.of()
        );

        assertEquals(
                List.of("npm", "run", "tinkr-build"),
                step.buildCommand(options)
        );
    }

    @Test
    void shouldThrowExceptionWhenMultipleProfilesAreConfigured() {
        BuildStep.Options options = new DefaultOptions(
                false, List.of("dev", "prod"), List.of(), List.of()
        );

        assertThrows(UnsupportedOperationException.class,
                () -> step.buildCommand(options));
    }
}

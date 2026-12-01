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

/**
 * Unit tests for {@link MavenBuildStep}.
 */
class MavenBuildStepTest {

    private final MavenBuildStep step = new MavenBuildStep();

    @Test
    void shouldBuildDeployCommandWhenPublishing() {
        BuildStep.Options options = new DefaultOptions(
                true, List.of(), List.of(), List.of()
        );

        assertEquals(List.of("mvn", "deploy"), step.buildCommand(options));
    }

    @Test
    void shouldBuildVerifyCommandWhenNotPublishing() {
        BuildStep.Options options = new DefaultOptions(
                false, List.of(), List.of(), List.of()
        );

        assertEquals(List.of("mvn", "verify"), step.buildCommand(options));
    }

    @Test
    void shouldIncludeProfiles() {
        BuildStep.Options options = new DefaultOptions(
                true, List.of("dev", "production"), List.of(), List.of()
        );

        assertEquals(List.of("mvn", "deploy", "-Pdev,production"), step.buildCommand(options));
    }

    @Test
    void shouldIncludePropertyArgs() {
        BuildStep.Options options = new DefaultOptions(
                true, List.of(), List.of("skipTests", "revision=1.0.0"), List.of()
        );

        assertEquals(
                List.of("mvn", "deploy", "-DskipTests", "-Drevision=1.0.0"),
                step.buildCommand(options)
        );
    }

    @Test
    void shouldIncludePackageManagerArgs() {
        BuildStep.Options options = new DefaultOptions(
                true, List.of(), List.of(), List.of("--batch-mode", "--offline")
        );

        assertEquals(
                List.of("mvn", "deploy", "--batch-mode", "--offline"),
                step.buildCommand(options)
        );
    }

    @Test
    void shouldIncludeAllConfiguredOptions() {
        BuildStep.Options options = new DefaultOptions(
                true,
                List.of("dev", "production"),
                List.of("skipTests", "revision=1.0.0"),
                List.of("--batch-mode")
        );

        assertEquals(
                List.of(
                        "mvn", "deploy",
                        "-Pdev,production",
                        "-DskipTests", "-Drevision=1.0.0",
                        "--batch-mode"
                ),
                step.buildCommand(options)
        );
    }
}

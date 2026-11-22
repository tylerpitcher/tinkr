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

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for {@link DefaultOptionsBuilder}.
 */
class DefaultOptionsBuilderTest {

    @Test
    void buildShouldUseDefaultOptions() {
        BuildStep.Options options = BuildStep.Options.builder().build();

        assertNotNull(options);
        assertTrue(options.publish());
        assertEquals(List.of(), options.profiles());
        assertEquals(List.of(), options.propertyArgs());
        assertEquals(List.of(), options.packageManagerArgs());
    }

    @Test
    void buildShouldUseConfiguredPublish() {
        BuildStep.Options options = BuildStep.Options.builder()
                .withPublish(false)
                .build();

        assertFalse(options.publish());
    }

    @Test
    void withPublishShouldOverwritePreviousValue() {
        BuildStep.Options options = BuildStep.Options.builder()
                .withPublish(false)
                .withPublish(true)
                .build();

        assertTrue(options.publish());
    }

    @Test
    void buildShouldUseConfiguredProfiles() {
        List<String> profiles = List.of("dev", "production");

        BuildStep.Options options = BuildStep.Options.builder()
                .withProfiles(profiles)
                .build();

        assertEquals(profiles, options.profiles());
    }

    @Test
    void withProfilesShouldAccumulateValues() {
        BuildStep.Options options = BuildStep.Options.builder()
                .withProfiles(List.of("dev"))
                .withProfiles(List.of("production"))
                .build();

        assertEquals(List.of("dev", "production"), options.profiles());
    }

    @Test
    void withProfilesShouldIgnoreNullValues() {
        BuildStep.Options options = BuildStep.Options.builder()
                .withProfiles(null)
                .build();

        assertEquals(List.of(), options.profiles());
    }

    @Test
    void buildShouldUseConfiguredPropertyArgs() {
        List<String> propertyArgs = List.of(
                "-DskipTests",
                "-Drevision=1.0.0"
        );

        BuildStep.Options options = BuildStep.Options.builder()
                .withPropertyArgs(propertyArgs)
                .build();

        assertEquals(propertyArgs, options.propertyArgs());
    }

    @Test
    void withPropertyArgsShouldAccumulateValues() {
        BuildStep.Options options = BuildStep.Options.builder()
                .withPropertyArgs(List.of("-DskipTests"))
                .withPropertyArgs(List.of("-Drevision=1.0.0"))
                .build();

        assertEquals(
                List.of("-DskipTests", "-Drevision=1.0.0"),
                options.propertyArgs()
        );
    }

    @Test
    void withPropertyArgsShouldIgnoreNullValues() {
        BuildStep.Options options = BuildStep.Options.builder()
                .withPropertyArgs(null)
                .build();

        assertEquals(List.of(), options.propertyArgs());
    }

    @Test
    void buildShouldUseConfiguredPackageManagerArgs() {
        List<String> packageManagerArgs = List.of(
                "--no-transfer-progress",
                "--batch-mode"
        );

        BuildStep.Options options = BuildStep.Options.builder()
                .withPackageManagerArgs(packageManagerArgs)
                .build();

        assertEquals(packageManagerArgs, options.packageManagerArgs());
    }

    @Test
    void withPackageManagerArgsShouldAccumulateValues() {
        BuildStep.Options options = BuildStep.Options.builder()
                .withPackageManagerArgs(List.of("--batch-mode"))
                .withPackageManagerArgs(List.of("--offline"))
                .build();

        assertEquals(
                List.of("--batch-mode", "--offline"),
                options.packageManagerArgs()
        );
    }

    @Test
    void withPackageManagerArgsShouldIgnoreNullValues() {
        BuildStep.Options options = BuildStep.Options.builder()
                .withPackageManagerArgs(null)
                .build();

        assertEquals(List.of(), options.packageManagerArgs());
    }

    @Test
    void builderMethodsShouldSupportMethodChaining() {
        BuildStep.OptionsBuilder builder = BuildStep.Options.builder();

        assertSame(builder, builder.withPublish(false));
        assertSame(builder, builder.withProfiles(List.of("dev")));
        assertSame(builder, builder.withPropertyArgs(List.of("-DskipTests")));
        assertSame(builder, builder.withPackageManagerArgs(List.of("--offline")));
    }

    @Test
    void buildShouldCreateIndependentOptionsInstances() {
        BuildStep.OptionsBuilder builder = BuildStep.Options.builder()
                .withPublish(false)
                .withProfiles(List.of("dev"))
                .withPropertyArgs(List.of("-DskipTests"))
                .withPackageManagerArgs(List.of("--offline"));

        BuildStep.Options first = builder.build();
        BuildStep.Options second = builder.build();

        assertNotSame(first, second);
        assertEquals(first.publish(), second.publish());
        assertEquals(first.profiles(), second.profiles());
        assertEquals(first.propertyArgs(), second.propertyArgs());
        assertEquals(first.packageManagerArgs(), second.packageManagerArgs());
    }
}

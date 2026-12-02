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

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Unit tests for {@link VersionValidator}.
 */
class VersionValidatorTest {

    @ParameterizedTest
    @ValueSource(strings = {
        "0.0.0",
        "1.0.0",
        "1.2.3",
        "10.20.30",
        "999.999.999"
    })
    void shouldAcceptValidVersions(String version) {
        assertDoesNotThrow(() -> VersionValidator.validate(version));
    }

    @ParameterizedTest
    @ValueSource(strings = {
        "1.0.0-alpha",
        "1.0.0-alpha.1",
        "1.0.0-0.3.7",
        "1.0.0-x.7.z.92",
        "1.0.0-x-y-z.--",
        "1.0.0-alpha-beta",
        "1.0.0-1a",
        "1.0.0-01a",
        "1.0.0-rc.1"
    })
    void shouldAcceptValidPreReleaseVersions(String version) {
        assertDoesNotThrow(() -> VersionValidator.validate(version));
    }

    @ParameterizedTest
    @ValueSource(strings = {
        "1.0.0+001",
        "1.0.0+20130313144700",
        "1.0.0+21AF26D3----117B344092BD",
        "1.0.0+build.123",
        "1.0.0-alpha+001",
        "1.0.0-beta+exp.sha.5114f85",
        "1.0.0-alpha.1+build.123"
    })
    void shouldAcceptValidBuildMetadata(String version) {
        assertDoesNotThrow(() -> VersionValidator.validate(version));
    }

    @ParameterizedTest
    @ValueSource(strings = {
        "01.0.0",
        "1.01.0",
        "1.0.01",
        "1",
        "1.0",
        "1.0.0.0",
        "v1.0.0",
        "1.0.0 ",
        " 1.0.0",
        "1.0.0-",
        "1.0.0+",
        "1.0.0-alpha.",
        "1.0.0-alpha..1",
        "1.0.0-.alpha",
        "1.0.0-alpha+",
        "1.0.0+build..123",
        "1.0.0+build.",
        "1.0.0+build+other",
        "1.0.0-alpha_beta",
        "1.0.0+build_metadata",
        "1.0.0-01",
        "1.0.0-00",
        "1.0.0-alpha.01",
        "1.0.0-001",
        "1.0.0-0001"
    })
    void shouldRejectInvalidVersions(String version) {
        assertThrows(
                IllegalArgumentException.class,
                () -> VersionValidator.validate(version)
        );
    }

    @ParameterizedTest
    @ValueSource(strings = {
        "",
        " ",
        "  ",
        "\t",
        "\n"
    })
    void shouldRejectBlankVersions(String version) {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> VersionValidator.validate(version)
        );

        assertEquals("Version cannot be null or blank", exception.getMessage());
    }

    @Test
    void shouldRejectNullVersion() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> VersionValidator.validate(null)
        );

        assertEquals("Version cannot be null or blank", exception.getMessage());
    }
}

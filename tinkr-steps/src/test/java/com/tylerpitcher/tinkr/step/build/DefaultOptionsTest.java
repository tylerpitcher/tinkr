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

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Unit tests for {@link DefaultOptions}.
 */
class DefaultOptionsTest {

    @Test
    void constructorShouldDefensivelyCopyLists() {
        List<String> profiles = new ArrayList<>(List.of("dev"));
        List<String> propertyArgs = new ArrayList<>(List.of("-DskipTests"));
        List<String> packageManagerArgs = new ArrayList<>(List.of("--offline"));

        DefaultOptions options = new DefaultOptions(
                true, profiles, propertyArgs, packageManagerArgs
        );

        profiles.add("production");
        propertyArgs.add("-Drevision=1.0.0");
        packageManagerArgs.add("--batch-mode");

        assertEquals(List.of("dev"), options.profiles());
        assertEquals(List.of("-DskipTests"), options.propertyArgs());
        assertEquals(List.of("--offline"), options.packageManagerArgs());
    }

    @Test
    void constructorShouldMakeListsImmutable() {
        DefaultOptions options = new DefaultOptions(
                true,
                List.of("dev"),
                List.of("-DskipTests"),
                List.of("--offline")
        );

        assertThrows(
                UnsupportedOperationException.class,
                () -> options.profiles().add("production")
        );
        assertThrows(
                UnsupportedOperationException.class,
                () -> options.propertyArgs().add("-Drevision=1.0.0")
        );
        assertThrows(
                UnsupportedOperationException.class,
                () -> options.packageManagerArgs().add("--batch-mode")
        );
    }
}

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

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Unit tests for {@link AbstractVersionStep}.
 */
class AbstractVersionStepTest {

    @Test
    void shouldReturnValidVersion() {
        MockVersionStep step = new MockVersionStep();
        VersionStep.Options options = new DefaultOptions("1.2.3");

        String version = step.resolveVersion(options);

        assertEquals("1.2.3", version);
    }

    @Test
    void shouldReturnPreReleaseVersion() {
        MockVersionStep step = new MockVersionStep();
        VersionStep.Options options = new DefaultOptions("1.2.3-SNAPSHOT");

        String version = step.resolveVersion(options);

        assertEquals("1.2.3-SNAPSHOT", version);
    }

    @Test
    void shouldThrowExceptionWhenVersionIsNull() {
        MockVersionStep step = new MockVersionStep();
        VersionStep.Options options = new DefaultOptions(null);

        assertThrows(
                IllegalArgumentException.class,
                () -> step.resolveVersion(options)
        );
    }

    @Test
    void shouldThrowExceptionWhenVersionIsInvalid() {
        MockVersionStep step = new MockVersionStep();
        VersionStep.Options options = new DefaultOptions("invalid");

        assertThrows(
                IllegalArgumentException.class,
                () -> step.resolveVersion(options)
        );
    }

    /**
     * Mock implementation of {@link MockVersionStep} for testing.
     */
    private static final class MockVersionStep extends AbstractVersionStep {
        @Override
        protected List<String> buildCommand(Options options) {
            return List.of();
        }
    }
}

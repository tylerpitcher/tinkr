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
package com.tylerpitcher.tinkr.cli.run.version;

import org.junit.jupiter.api.Test;
import picocli.CommandLine;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for {@link VersionMixin}.
 */
class VersionMixinTest {

    @Test
    void versionShouldBeRequired() {
        MockVersionCommand command = new MockVersionCommand();
        CommandLine commandLine = new CommandLine(command);

        int exitCode = commandLine.execute();

        assertEquals(2, exitCode);
    }

    @Test
    void versionShouldAcceptLongOption() {
        MockVersionCommand command = new MockVersionCommand();
        CommandLine commandLine = new CommandLine(command);

        int exitCode = commandLine.execute("--project-version", "1.2.3");

        assertEquals(0, exitCode);
        assertEquals("1.2.3", command.mixin.version());
    }

    @Test
    void versionShouldAcceptShortOption() {
        MockVersionCommand command = new MockVersionCommand();
        CommandLine commandLine = new CommandLine(command);

        int exitCode = commandLine.execute("-v", "2.0.0");

        assertEquals(0, exitCode);
        assertEquals("2.0.0", command.mixin.version());
    }

    /**
     * Mock version command for testing mixin.
     */
    @CommandLine.Command
    private static final class MockVersionCommand implements Runnable {

        @CommandLine.Mixin
        private VersionMixin mixin;


        @Override
        public void run() {

        }
    }
}

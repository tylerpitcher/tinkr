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
package com.tylerpitcher.tinkr.cli.run.build;

import com.tylerpitcher.tinkr.cli.MockMixinCommand;
import org.junit.jupiter.api.Test;
import picocli.CommandLine;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for {@link BuildMixin}.
 */
class BuildMixinTest {

    @Test
    void publishShouldDefaultToTrue() {
        BuildMixin mixin = new BuildMixin();
        CommandLine commandLine = new CommandLine(new MockMixinCommand<>(mixin));

        assertEquals(0, commandLine.execute());

        assertTrue(mixin.publish());
    }

    @Test
    void publishShouldAcceptFalseValue() {
        BuildMixin mixin = new BuildMixin();
        CommandLine commandLine = new CommandLine(new MockMixinCommand<>(mixin));

        int exitCode = commandLine.execute("--publish=false");

        assertEquals(0, exitCode);
        assertFalse(mixin.publish());
    }

    @Test
    void profilesShouldDefaultToNull() {
        BuildMixin mixin = new BuildMixin();
        CommandLine commandLine = new CommandLine(new MockMixinCommand<>(mixin));

        assertEquals(0, commandLine.execute());

        assertNull(mixin.profiles());
    }

    @Test
    void profilesShouldAcceptConfiguredValues() {
        BuildMixin mixin = new BuildMixin();
        CommandLine commandLine = new CommandLine(new MockMixinCommand<>(mixin));

        int exitCode = commandLine.execute(
                "--profiles", "dev",
                "--profiles", "production"
        );

        assertEquals(0, exitCode);
        assertEquals(List.of("dev", "production"), mixin.profiles());
    }

    @Test
    void propertyArgsShouldAcceptConfiguredValues() {
        BuildMixin mixin = new BuildMixin();
        CommandLine commandLine = new CommandLine(new MockMixinCommand<>(mixin));

        int exitCode = commandLine.execute(
                "--property=-DskipTests",
                "--property=-Drevision=1.0.0"
        );

        assertEquals(0, exitCode);
        assertEquals(
                List.of("-DskipTests", "-Drevision=1.0.0"),
                mixin.propertyArgs()
        );
    }

    @Test
    void projectToolArgsShouldAcceptConfiguredValues() {
        BuildMixin mixin = new BuildMixin();
        CommandLine commandLine = new CommandLine(new MockMixinCommand<>(mixin));

        int exitCode = commandLine.execute(
                "--project-tool-args=--offline",
                "--project-tool-args=--batch-mode"
        );

        assertEquals(0, exitCode);
        assertEquals(
                List.of("--offline", "--batch-mode"),
                mixin.projectToolArgs()
        );
    }
}

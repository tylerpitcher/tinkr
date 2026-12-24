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
package com.tylerpitcher.tinkr.cli.run;

import com.tylerpitcher.tinkr.engine.tool.ProjectTool;
import com.tylerpitcher.tinkr.engine.tool.ProjectToolResolver;
import org.junit.jupiter.api.Test;
import picocli.CommandLine;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Unit tests for {@link ProjectToolMixin}.
 */
class ProjectToolMixinTest {

    @Test
    void projectToolShouldAutomaticallyResolveWhenNotProvided() {
        MockProjectToolCommand command = new MockProjectToolCommand();
        CommandLine commandLine = new CommandLine(command);

        assertEquals(0, commandLine.execute());

        assertEquals(
                ProjectToolResolver.resolve(ProjectToolMixin.PROJECT_DIR),
                command.mixin.projectTool()
        );
    }

    @Test
    void projectToolShouldAcceptLowercaseValue() {
        assertProjectTool("maven", ProjectTool.MAVEN);
    }

    @Test
    void projectToolShouldAcceptUppercaseValue() {
        assertProjectTool("MAVEN", ProjectTool.MAVEN);
    }

    @Test
    void projectToolShouldAcceptMixedCaseValue() {
        assertProjectTool("MaVeN", ProjectTool.MAVEN);
    }

    @Test
    void projectToolShouldAcceptHelmValue() {
        assertProjectTool("helm", ProjectTool.HELM);
    }

    @Test
    void projectToolShouldAcceptNpmValue() {
        assertProjectTool("npm", ProjectTool.NPM);
    }

    @Test
    void projectToolShouldAcceptNone() {
        assertProjectTool("NONE", ProjectTool.NONE);
    }

    @Test
    void projectToolShouldRejectInvalidValue() {
        MockProjectToolCommand command = new MockProjectToolCommand();
        CommandLine commandLine = new CommandLine(command);

        int exitCode = commandLine.execute("--project-tool", "invalid");

        assertNotNull(commandLine);
        assertEquals(2, exitCode);
    }

    private void assertProjectTool(String value, ProjectTool expected) {
        MockProjectToolCommand command = new MockProjectToolCommand();
        CommandLine commandLine = new CommandLine(command);

        int exitCode = commandLine.execute("--project-tool", value);

        assertEquals(0, exitCode);
        assertEquals(expected, command.mixin.projectTool());
    }

    /**
     * Mock project command for testing mixin.
     */
    @CommandLine.Command
    private static final class MockProjectToolCommand implements Runnable {

        @CommandLine.Mixin
        private ProjectToolMixin mixin;

        @Override
        public void run() {

        }
    }
}

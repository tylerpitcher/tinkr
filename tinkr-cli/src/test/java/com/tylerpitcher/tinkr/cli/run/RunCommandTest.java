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

import org.junit.jupiter.api.Test;
import picocli.CommandLine;

import java.io.PrintWriter;
import java.io.StringWriter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for {@link RunCommand}.
 */
class RunCommandTest {

    @Test
    void shouldRegisterBuildAndVersionSubcommands() {
        CommandLine commandLine = new CommandLine(new RunCommand());

        assertTrue(commandLine.getSubcommands().containsKey("build"));
        assertTrue(commandLine.getSubcommands().containsKey("version"));
    }

    @Test
    void shouldRequireSubcommand() {
        RunCommand command = new RunCommand();
        CommandLine commandLine = new CommandLine(command);

        commandLine.parseArgs();

        CommandLine.ParameterException exception = assertThrows(
                CommandLine.ParameterException.class,
                command::run
        );

        assertEquals("Missing required subcommand.", exception.getMessage());
    }

    @Test
    void shouldDisplayHelp() {
        CommandLine commandLine = new CommandLine(new RunCommand());
        StringWriter output = new StringWriter();

        commandLine.setOut(new PrintWriter(output));

        int exitCode = commandLine.execute("--help");

        assertEquals(0, exitCode);
        assertTrue(output.toString().contains("Run one or more Tinkr steps."));
        assertTrue(output.toString().contains("build"));
        assertTrue(output.toString().contains("version"));
    }
}

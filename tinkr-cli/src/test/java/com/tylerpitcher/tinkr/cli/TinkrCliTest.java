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
package com.tylerpitcher.tinkr.cli;

import org.junit.jupiter.api.Test;
import picocli.CommandLine;

import java.io.ByteArrayOutputStream;
import java.io.PrintWriter;
import java.util.logging.Level;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for {@link TinkrCli}.
 */
class TinkrCliTest {

    @Test
    void invokeCLIShouldReturnZero() {
        int exitCode = TinkrCli.invokeCLI(new String[]{});

        assertEquals(0, exitCode);
    }

    @Test
    void executeShouldDisplayUsageWhenHelpIsRequested() {
        CommandLine commandLine = new CommandLine(new TinkrCli());
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        commandLine.setOut(new PrintWriter(output));

        int exitCode = commandLine.execute("--help");

        assertEquals(0, exitCode);
        assertTrue(output.toString().contains("Usage: tinkr"));
        assertTrue(output.toString().contains("--help"));
        assertTrue(output.toString().contains("--version"));
    }

    @Test
    void configureLoggingShouldSetInfoLevelWhenDebugIsFalse() {
        TinkrCli.configureLogging(new String[]{});

        assertEquals(Level.INFO, Logger.getLogger("").getLevel());
    }

    @Test
    void configureLoggingShouldSetFineLevelWhenDebugIsTrue() {
        TinkrCli.configureLogging(new String[]{"--debug"});

        assertEquals(Level.FINE, Logger.getLogger("").getLevel());
    }
}

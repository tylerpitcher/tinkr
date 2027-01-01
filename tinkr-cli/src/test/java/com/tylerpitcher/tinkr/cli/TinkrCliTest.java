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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import picocli.CommandLine;

import java.io.ByteArrayOutputStream;
import java.io.PrintWriter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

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
    void configureLoggingShouldDefaultToInfo() {
        TinkrCli.configureLogging(new String[]{});

        Logger logger = LoggerFactory.getILoggerFactory()
                .getLogger(Logger.ROOT_LOGGER_NAME);

        assertTrue(logger.isInfoEnabled());
        assertFalse(logger.isDebugEnabled());
    }

    @Test
    void configureLoggingShouldSetDebugLevelWhenDebugIsTrue() {
        TinkrCli.configureLogging(new String[]{"--debug"});

        Logger logger = LoggerFactory.getILoggerFactory()
                .getLogger(Logger.ROOT_LOGGER_NAME);

        assertTrue(logger.isDebugEnabled());
    }
}

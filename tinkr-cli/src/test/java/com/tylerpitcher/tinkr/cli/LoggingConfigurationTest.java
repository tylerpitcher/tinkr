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

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

/**
 * Unit tests for {@link LoggingConfiguration}.
 */
class LoggingConfigurationTest {

    private final Logger rootLogger = Logger.getLogger("");
    private Handler[] originalHandlers;
    private Level originalLevel;

    @BeforeEach
    void setUp() {
        originalHandlers = rootLogger.getHandlers();
        originalLevel = rootLogger.getLevel();
    }

    @AfterEach
    void tearDown() {
        for (Handler handler : rootLogger.getHandlers()) {
            rootLogger.removeHandler(handler);
        }

        for (Handler handler : originalHandlers) {
            rootLogger.addHandler(handler);
        }

        rootLogger.setLevel(originalLevel);
    }

    @Test
    void configureShouldSetRootLoggerLevelToInfo() {
        LoggingConfiguration.configure();

        assertEquals(Level.INFO, rootLogger.getLevel());
    }

    @Test
    void configureShouldRegisterConsoleHandler() {
        LoggingConfiguration.configure();

        assertEquals(1, rootLogger.getHandlers().length);
        assertInstanceOf(
                java.util.logging.ConsoleHandler.class,
                rootLogger.getHandlers()[0]
        );
    }

    @Test
    void configureShouldUseLogFormatter() {
        LoggingConfiguration.configure();

        Handler handler = rootLogger.getHandlers()[0];

        assertInstanceOf(LogFormatter.class, handler.getFormatter());
    }

    @Test
    void setDebugLevelShouldSetRootLoggerLevelToFine() {
        LoggingConfiguration.setDebugLevel();

        assertEquals(Level.FINE, rootLogger.getLevel());
    }
}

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

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.logging.Level;
import java.util.logging.LogRecord;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for {@link LogFormatter}.
 */
class LogFormatterTest {

    private final LogFormatter formatter = new LogFormatter();

    @Test
    void formatShouldIncludeTimestampLevelAndMessage() {
        LogRecord record = new LogRecord(Level.INFO, "Building project");
        record.setInstant(Instant.parse("2026-12-25T21:10:34Z"));

        String formatted = formatter.format(record);

        String expectedTime = DateTimeFormatter.ofPattern("HH:mm:ss")
                .withZone(ZoneId.systemDefault())
                .format(record.getInstant());

        assertTrue(formatted.contains(expectedTime));
        assertTrue(formatted.contains("INFO "));
        assertTrue(formatted.contains("Building project"));
    }

    @Test
    void formatShouldWriteSingleLine() {
        LogRecord record = new LogRecord(Level.INFO, "Building project");

        String formatted = formatter.format(record);

        assertEquals(1, formatted.lines().count());
    }

    @Test
    void formatShouldIncludeFormattedMessage() {
        LogRecord record = new LogRecord(Level.INFO, "Building {0}");
        record.setParameters(new Object[]{"project"});

        String formatted = formatter.format(record);

        assertTrue(formatted.contains("Building project"));
    }
}

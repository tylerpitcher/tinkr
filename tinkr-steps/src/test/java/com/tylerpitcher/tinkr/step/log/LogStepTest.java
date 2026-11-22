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
package com.tylerpitcher.tinkr.step.log;

import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.read.ListAppender;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.slf4j.LoggerFactory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for {@link LogStep}.
 */
class LogStepTest {

    private final Logger logger =
            (Logger) LoggerFactory.getLogger(DefaultLogStep.class);

    private final ListAppender<ILoggingEvent> appender =
            new ListAppender<>();

    private LogStep step;

    @BeforeEach
    void setUp() {
        appender.start();
        logger.addAppender(appender);

        step = LogStep.create();
    }

    @AfterEach
    void tearDown() {
        logger.detachAppender(appender);
        appender.stop();
    }

    @Test
    void createShouldReturnLogStep() {
        assertNotNull(step);
    }

    @Test
    void identityShouldReturnLog() {
        assertEquals("log", step.identity());
    }

    @Test
    void optionsTypeShouldReturnOptionsClass() {
        assertEquals(LogStep.Options.class, step.optionsType());
    }

    @Test
    void runShouldLogConfiguredMessage() {
        LogStep.Options options = LogStep.Options.builder()
                .withMessage("Hello Tinkr")
                .build();

        step.run(options);

        assertEquals(1, appender.list.size());
        assertEquals("Msg: Hello Tinkr",
                appender.list.getFirst().getFormattedMessage());
        assertEquals("INFO",
                appender.list.getFirst().getLevel().levelStr);
    }

    @Test
    void runShouldNotLogBeforeExecution() {
        assertTrue(appender.list.isEmpty());
    }
}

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

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Unit tests for {@link LogStep.OptionsBuilder}.
 */
class OptionsBuilderTest {

    @Test
    void buildShouldUseConfiguredMessage() {
        LogStep.Options options = LogStep.Options.builder()
                .withMessage("Hello Tinkr")
                .build();

        assertNotNull(options);
        assertEquals("Hello Tinkr", options.message());
    }

    @Test
    void withMessageShouldOverwritePreviousMessage() {
        LogStep.Options options = LogStep.Options.builder()
                .withMessage("First")
                .withMessage("Second")
                .build();

        assertEquals("Second", options.message());
    }

    @Test
    void buildShouldAllowMissingMessage() {
        LogStep.Options options = LogStep.Options.builder().build();

        assertNull(options.message());
    }

    @Test
    void buildShouldCreateIndependentOptionsInstances() {
        LogStep.OptionsBuilder builder = LogStep.Options.builder()
                .withMessage("Hello Tinkr");

        LogStep.Options first = builder.build();
        LogStep.Options second = builder.build();

        assertNotSame(first, second);
        assertEquals(first.message(), second.message());
    }
}

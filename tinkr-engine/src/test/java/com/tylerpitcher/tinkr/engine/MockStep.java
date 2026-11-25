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
package com.tylerpitcher.tinkr.engine;

import com.tylerpitcher.tinkr.engine.sdk.Step;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

/**
 * Mock implementation of {@link Step} that captures execution details
 * for use in unit tests.
 */
class MockStep implements Step<MockStep.MockOptions> {

    static final String IDENTITY = "mock";

    private MockOptions receivedOptions;

    private int executionCount;

    @Override
    public Class<MockOptions> optionsType() {
        return MockOptions.class;
    }

    @Override
    public void run(MockOptions options) {
        receivedOptions = options;
        executionCount++;
    }

    public void assertExecuted() {
        assertEquals(1, executionCount);
    }

    public void assertNotExecuted() {
        assertEquals(0, executionCount);
    }

    public void assertExecutedWith(MockOptions expected) {
        assertExecuted();
        assertSame(expected, receivedOptions);
    }

    /**
     * Empty options record used in tests.
     */
    record MockOptions() {
    }
}

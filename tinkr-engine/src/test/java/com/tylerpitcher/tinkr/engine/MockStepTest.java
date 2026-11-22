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

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Unit tests for {@link MockStep}.
 */
class MockStepTest {

    @Test
    void shouldExposeIdentity() {
        MockStep step = new MockStep();

        assertEquals("mock", step.identity());
    }

    @Test
    void shouldExposeOptionsType() {
        MockStep step = new MockStep();

        assertEquals(MockStep.MockOptions.class, step.optionsType());
    }

    @Test
    void shouldRecordExecution() {
        MockStep step = new MockStep();

        step.run(new MockStep.MockOptions());

        step.assertExecuted();
    }

    @Test
    void shouldRecordReceivedOptions() {
        MockStep step = new MockStep();
        MockStep.MockOptions options = new MockStep.MockOptions();

        step.run(options);

        step.assertExecutedWith(options);
    }

    @Test
    void shouldTrackMultipleExecutions() {
        MockStep step = new MockStep();

        step.run(new MockStep.MockOptions());
        step.run(new MockStep.MockOptions());

        assertThrows(AssertionError.class, step::assertExecuted);
    }

    @Test
    void shouldFailWhenAssertingExecutionBeforeRunning() {
        MockStep step = new MockStep();

        assertThrows(AssertionError.class, step::assertExecuted);
    }

    @Test
    void shouldFailWhenAssertingNonExecutionAfterRunning() {
        MockStep step = new MockStep();

        step.run(new MockStep.MockOptions());

        assertThrows(AssertionError.class, step::assertNotExecuted);
    }

    @Test
    void shouldFailWhenAssertingDifferentOptions() {
        MockStep step = new MockStep();
        MockStep.MockOptions received = new MockStep.MockOptions();
        MockStep.MockOptions expected = new MockStep.MockOptions();

        step.run(received);

        assertThrows(AssertionError.class,
                () -> step.assertExecutedWith(expected));
    }
}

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
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Unit tests for {@link StepRunner}.
 */
class StepRunnerTest {

    @Test
    void shouldRunStepWithValidOptions() {
        MockStep step = new MockStep();
        MockStep.MockOptions options = new MockStep.MockOptions();

        StepRunner.run(step, options);

        step.assertExecutedWith(options);
    }

    @Test
    void shouldRejectNullOptions() {
        MockStep step = new MockStep();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> StepRunner.run(step, null)
        );

        assertEquals("Options cannot be null", exception.getMessage());
        step.assertNotExecuted();
    }

    @Test
    void shouldRejectInvalidOptionsType() {
        MockStep step = new MockStep();

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> StepRunner.run(step, "invalid")
        );

        assertEquals(
                "Expected %s but received %s".formatted(
                        MockStep.MockOptions.class.getName(),
                        String.class.getName()
                ),
                exception.getMessage()
        );

        step.assertNotExecuted();
    }

    @Test
    void shouldRejectNullOptionsType() {
        Step<MockStep.MockOptions> step = new Step<>() {

            @Override
            public String identity() {
                return "invalid";
            }

            @Override
            public Class<MockStep.MockOptions> optionsType() {
                return null;
            }

            @Override
            public void run(MockStep.MockOptions options) {
                throw new AssertionError("Step should not execute");
            }
        };

        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> StepRunner.run(step, new MockStep.MockOptions())
        );

        assertEquals(
                "Step declared a null options type",
                exception.getMessage()
        );
    }
}

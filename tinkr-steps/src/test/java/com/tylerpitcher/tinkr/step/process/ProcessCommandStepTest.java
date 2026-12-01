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
package com.tylerpitcher.tinkr.step.process;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.verify;

/**
 * Unit tests for {@link ProcessCommandStep}.
 */
class ProcessCommandStepTest {

    private ProcessRunner processRunner;
    private MockCommandStep step;

    @BeforeEach
    public void setUp() {
        processRunner = mock(ProcessRunner.class);
        step = spy(new MockCommandStep(processRunner));

        doReturn(processRunner).when(step).createProcessRunner();
    }

    @Test
    public void shouldBuildCommandFromOptions() {
        MockCommandStep.Options options = new MockCommandStep.Options(List.of());

        step.run(options);

        verify(step).buildCommand(options);
    }

    @Test
    public void shouldCreateProcessRunner() {
        MockCommandStep.Options options = new MockCommandStep.Options(List.of());

        step.run(options);

        verify(step).createProcessRunner();
    }

    @Test
    public void shouldExecuteCommand() {
        MockCommandStep.Options options = new MockCommandStep.Options(List.of());

        step.run(options);

        verify(processRunner).run(List.of("mock"));
    }
}

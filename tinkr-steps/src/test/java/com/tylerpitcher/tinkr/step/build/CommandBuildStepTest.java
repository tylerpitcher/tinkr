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
package com.tylerpitcher.tinkr.step.build;

import com.tylerpitcher.tinkr.step.ProcessRunner;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

/**
 * Unit tests for {@link CompositeBuildStep}.
 */
class CommandBuildStepTest {

    @Test
    void shouldRunBuildCommand() {
        AtomicBoolean commandBuilt = new AtomicBoolean();
        AtomicBoolean processRunnerCreated = new AtomicBoolean();
        ProcessRunner processRunner = mock(ProcessRunner.class);

        CommandBuildStep step = new MockCommandBuildStep(commandBuilt, processRunnerCreated, processRunner);

        step.run(BuildStep.Options.builder().build());

        assertTrue(commandBuilt.get());
        assertTrue(processRunnerCreated.get());
        verify(processRunner).run("mock");
    }

    @Test
    void shouldAddPackageManagerArgsToCommand() {
        List<String> command = new ArrayList<>(List.of("mvn", "clean"));
        BuildStep.Options options = BuildStep.Options.builder()
                .withPackageManagerArgs(List.of("--batch-mode", "--offline"))
                .build();

        CommandBuildStep.addPackageManagerArgs(command, options);

        assertEquals(
                List.of("mvn", "clean", "--batch-mode", "--offline"),
                command
        );
    }

    @Test
    void shouldLeaveCommandUnchangedWhenPackageManagerArgsAreEmpty() {
        List<String> command = new ArrayList<>(List.of("mvn", "clean"));
        BuildStep.Options options = BuildStep.Options.builder().build();

        CommandBuildStep.addPackageManagerArgs(command, options);

        assertEquals(List.of("mvn", "clean"), command);
    }

    @Test
    void shouldLeaveCommandUnchangedWhenPackageManagerArgsAreNull() {
        List<String> command = new ArrayList<>(List.of("mvn", "clean"));
        BuildStep.Options options = new BuildStep.Options() {
            @Override
            public boolean publish() {
                return true;
            }

            @Override
            public List<String> profiles() {
                return List.of();
            }

            @Override
            public List<String> propertyArgs() {
                return List.of();
            }

            @Override
            public List<String> packageManagerArgs() {
                return null;
            }
        };

        CommandBuildStep.addPackageManagerArgs(command, options);

        assertEquals(List.of("mvn", "clean"), command);
    }
}

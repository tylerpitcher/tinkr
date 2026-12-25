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
package com.tylerpitcher.tinkr.cli.run.version;

import com.tylerpitcher.tinkr.cli.run.RunCommand;
import com.tylerpitcher.tinkr.engine.step.StepRunner;
import com.tylerpitcher.tinkr.step.version.VersionStep;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import picocli.CommandLine;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mockStatic;

/**
 * Unit tests for {@link VersionCommand}.
 */
class VersionCommandTest {

    @Test
    void shouldInvokeStepRunnerWithConfiguredOptions() {
        try (MockedStatic<StepRunner> stepRunner = mockStatic(StepRunner.class)) {
            CommandLine commandLine = new CommandLine(new RunCommand());

            int exitCode = commandLine.execute(
                    "version",
                    "--project-version", "1.2.3",
                    "--project-tool", "maven"
            );

            assertEquals(0, exitCode);

            stepRunner.verify(() -> StepRunner.run(
                    any(),
                    any(VersionStep.Options.class)
            ));
        }
    }
}

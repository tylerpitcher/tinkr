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
package com.tylerpitcher.tinkr.cli.run.build;

import com.tylerpitcher.tinkr.cli.run.RunCommand;
import com.tylerpitcher.tinkr.engine.step.StepRunner;
import com.tylerpitcher.tinkr.step.build.BuildStep;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import picocli.CommandLine;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mockStatic;

/**
 * Unit tests for {@link BuildCommand}.
 */
class BuildCommandTest {

    @Test
    void shouldInvokeStepRunnerWithConfiguredOptions() {
        try (MockedStatic<StepRunner> stepRunner = mockStatic(StepRunner.class)) {
            CommandLine commandLine = new CommandLine(new RunCommand());

            int exitCode = commandLine.execute(
                    "build",
                    "--project-tool", "maven",
                    "--publish=false",
                    "--profiles", "dev",
                    "--profiles", "prod",
                    "--property", "-DskipTests",
                    "--project-tool-args", "--offline"
            );

            assertEquals(0, exitCode);

            stepRunner.verify(() -> StepRunner.run(
                    any(),
                    any(BuildStep.Options.class)
            ));
        }
    }
}

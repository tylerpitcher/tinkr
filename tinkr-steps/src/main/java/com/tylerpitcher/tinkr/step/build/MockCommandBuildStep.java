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

import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Test implementation of {@link CommandBuildStep} that provides a mock command
 * and process runner.
 */
final class MockCommandBuildStep extends CommandBuildStep {
    private final AtomicBoolean commandBuilt;
    private final AtomicBoolean processRunnerCreated;
    private final ProcessRunner processRunner;

    MockCommandBuildStep(AtomicBoolean commandBuilt, AtomicBoolean processRunnerCreated, ProcessRunner processRunner) {
        this.commandBuilt = commandBuilt;
        this.processRunnerCreated = processRunnerCreated;
        this.processRunner = processRunner;
    }

    @Override
    String buildCommand(Options options) {
        commandBuilt.set(true);
        return "mock";
    }

    @Override
    ProcessRunner createProcessRunner() {
        processRunnerCreated.set(true);
        return processRunner;
    }
}

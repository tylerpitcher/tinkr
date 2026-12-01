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

import com.tylerpitcher.tinkr.step.PackageManagerOptions;

import java.util.ArrayList;
import java.util.List;

/**
 * Mock implementation of {@link ProcessCommandStep} for testing command execution.
 */
final class MockCommandStep extends ProcessCommandStep<MockCommandStep.Options> {

    private final ProcessRunner processRunner;

    MockCommandStep(ProcessRunner processRunner) {
        this.processRunner = processRunner;
    }

    @Override
    public Class<Options> optionsType() {
        return Options.class;
    }

    @Override
    protected List<String> buildCommand(Options options) {
        List<String> command = new ArrayList<>();
        command.add("mock");
        addPackageManagerArgs(command, options);
        return command;
    }

    @Override
    protected ProcessRunner createProcessRunner() {
        return processRunner;
    }

    /**
     * Options for configuring the mock command step.
     *
     * @param packageManagerArgs additional package manager arguments
     */
    record Options(List<String> packageManagerArgs) implements PackageManagerOptions {
    }
}

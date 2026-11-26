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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

/**
 * Base implementation of {@link BuildStep} for steps that construct
 * package manager commands.
 *
 * <p>Provides shared command argument handling and delegates command
 * construction to package manager-specific implementations.</p>
 */
abstract sealed class CommandBuildStep implements BuildStep
    permits MavenBuildStep, NpmBuildStep, MockCommandBuildStep {

    protected final Logger log = LoggerFactory.getLogger(getClass().getName());

    public void run(Options options) {
        log.info("Building command from options");
        String command = buildCommand(options);

        log.info("Running command: {}", command);
        ProcessRunner runner = createProcessRunner();
        runner.run(command);
    }

    ProcessRunner createProcessRunner() {
        return new ProcessRunner();
    }

    abstract String buildCommand(Options options);

    static void addPackageManagerArgs(List<String> command, Options options) {
        List<String> args = options.packageManagerArgs();
        if (args != null && !args.isEmpty()) {
            command.addAll(args);
        }
    }
}

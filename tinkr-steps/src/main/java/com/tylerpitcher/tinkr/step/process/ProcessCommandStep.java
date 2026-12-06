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

import com.tylerpitcher.tinkr.engine.sdk.Step;
import com.tylerpitcher.tinkr.step.PackageManagerOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

/**
 * Base implementation for steps that execute external processes.
 *
 * <p>Provides a common execution lifecycle for building and running commands
 * from step options. Subclasses are responsible for constructing the command
 * appropriate to their specific operation.</p>
 *
 * @param <T> the type of options required to build the command
 */
public abstract class ProcessCommandStep<T> implements Step<T> {

    /**
     * Logger used for recording process command execution updates.
     */
    protected final Logger log = LoggerFactory.getLogger(getClass().getName());

    /**
     * Creates a process command step.
     */
    protected ProcessCommandStep() {
    }

    /**
     * Builds and executes the command using the supplied options.
     *
     * @param options the options used to build the command
     */
    @Override
    public final void run(T options) {
        log.info("Building command from options");
        List<String> command = buildCommand(options);

        log.info("Running command: {}", command);
        ProcessRunner runner = createProcessRunner();
        runner.run(command);
    }

    /**
     * Builds the command to be executed.
     *
     * @param options the options used to construct the command
     * @return the command to execute
     */
    protected abstract List<String> buildCommand(T options);

    /**
     * Adds additional package manager arguments to the command when supported
     * by the supplied options.
     *
     * <p>Options that do not implement {@link PackageManagerOptions}, or provide
     * no additional arguments, are ignored.</p>
     *
     * @param command the command arguments to append to
     * @param options the options containing additional package manager arguments
     */
    protected final void addPackageManagerArgs(List<String> command, T options) {
        if (options instanceof PackageManagerOptions pmOptions) {
            List<String> args = pmOptions.packageManagerArgs();
            if (args != null && !args.isEmpty()) {
                command.addAll(args);
            }
        }
    }

    /**
     * Creates the process runner used to execute the command.
     *
     * @return a process runner
     */
    ProcessRunner createProcessRunner() {
        return new ProcessRunner();
    }
}

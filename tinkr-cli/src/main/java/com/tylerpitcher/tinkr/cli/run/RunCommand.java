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
package com.tylerpitcher.tinkr.cli.run;

import com.tylerpitcher.tinkr.cli.TinkrCliVersionProvider;
import com.tylerpitcher.tinkr.cli.run.build.BuildCommand;
import com.tylerpitcher.tinkr.cli.run.version.VersionCommand;
import com.tylerpitcher.tinkr.engine.step.StepRegistry;
import com.tylerpitcher.tinkr.step.CatalogRegistries;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Spec;

/**
 * Parent command for running Tinkr steps.
 */
@Command(
        name = "run",
        description = "Run one or more Tinkr steps.",
        mixinStandardHelpOptions = true,
        versionProvider = TinkrCliVersionProvider.class,
        subcommands = {
            BuildCommand.class,
            VersionCommand.class
        }
)
public class RunCommand implements Runnable {

    /**
     * Registry containing the available Tinkr steps.
     */
    public final StepRegistry registry = CatalogRegistries.loaded();

    @Spec
    private CommandLine.Model.CommandSpec spec;

    /**
     * Creates the parent command for running Tinkr steps.
     */
    public RunCommand() {
    }

    @Override
    public void run() {
        throw new CommandLine.ParameterException(spec.commandLine(),
                "Missing required subcommand.");
    }
}

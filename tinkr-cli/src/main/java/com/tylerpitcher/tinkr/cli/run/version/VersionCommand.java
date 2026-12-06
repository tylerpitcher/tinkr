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

import com.tylerpitcher.tinkr.cli.TinkrCliVersionProvider;
import com.tylerpitcher.tinkr.cli.run.RunCommand;
import com.tylerpitcher.tinkr.cli.run.PackageManagerMixin;
import com.tylerpitcher.tinkr.engine.StepRunner;
import com.tylerpitcher.tinkr.engine.sdk.Step;
import com.tylerpitcher.tinkr.step.version.VersionStep;
import picocli.CommandLine.Command;
import picocli.CommandLine.Mixin;
import picocli.CommandLine.ParentCommand;

/**
 * Command for running version step.
 */
@Command(
        name = VersionStep.IDENTITY,
        description = "Run version step.",
        mixinStandardHelpOptions = true,
        versionProvider = TinkrCliVersionProvider.class
)
public class VersionCommand implements Runnable {

    @ParentCommand
    private RunCommand parent;

    @Mixin
    private VersionMixin versionMixin;

    @Mixin
    private PackageManagerMixin packageManagerMixin;

    /**
     * Creates the command for running the version step.
     */
    public VersionCommand() {
    }

    @Override
    public void run() {
        Step<?> step = parent.registry.find(VersionStep.IDENTITY, packageManagerMixin.packageManager);
        StepRunner.run(step, versionMixin);
    }
}

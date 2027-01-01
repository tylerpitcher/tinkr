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
package com.tylerpitcher.tinkr.cli;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.LoggerContext;
import com.tylerpitcher.tinkr.cli.run.RunCommand;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

import java.util.Arrays;

/**
 * Command-line entry point for the Tinkr automation framework.
 *
 * <p>Configures the root CLI command, provides standard help and version
 * options, and delegates command-line processing to Picocli.</p>
 */
@Command(
    name = "tinkr",
    description = "An extensible CI/CD automation framework for building and shipping code.",
    mixinStandardHelpOptions = true,
    versionProvider = TinkrCliVersionProvider.class,
    subcommands = {
        RunCommand.class
    }
)
public class TinkrCli implements Runnable {

    private static final Logger LOG = LoggerFactory.getLogger(TinkrCli.class);

    @Option(
            names = "--debug",
            description = "Enable debug mode."
    )
    private boolean debug;

    /**
     * Creates the Tinkr CLI entry point.
     */
    public TinkrCli() {
    }

    @Override
    public void run() {
        LOG.info("Welcome to Tinkr!");
    }

    static void main(String[] args) {
        configureLogging(args);
        System.exit(invokeCLI(args));
    }

    static void configureLogging(String[] args) {
        boolean debug = Arrays.asList(args).contains("--debug");
        if (debug) {
            LoggerContext ctx = (LoggerContext) LoggerFactory.getILoggerFactory();
            ctx.getLogger(Logger.ROOT_LOGGER_NAME).setLevel(Level.DEBUG);
            LOG.debug("Debug mode enabled");
        }
    }

    static int invokeCLI(String[] args) {
        CommandLine commandLine = new CommandLine(new TinkrCli());
        return commandLine.execute(args);
    }
}

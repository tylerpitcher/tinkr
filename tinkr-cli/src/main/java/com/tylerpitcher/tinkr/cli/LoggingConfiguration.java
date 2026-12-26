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

import java.util.logging.ConsoleHandler;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Configures the logging system for the Tinkr CLI.
 *
 * <p>Replaces the default root logger handlers with a console handler
 * configured to use the Tinkr log formatter. The root logger is configured
 * to log messages at {@link Level#INFO} and above.</p>
 */
final class LoggingConfiguration {

    private static final Logger ROOT_LOGGER = Logger.getLogger("");

    static void configure() {
        for (Handler handler : ROOT_LOGGER.getHandlers()) {
            ROOT_LOGGER.removeHandler(handler);
        }

        ConsoleHandler handler = new ConsoleHandler();
        handler.setLevel(Level.ALL);
        handler.setFormatter(new LogFormatter());

        ROOT_LOGGER.addHandler(handler);
        ROOT_LOGGER.setLevel(Level.INFO);
    }

    static void setDebugLevel() {
        ROOT_LOGGER.setLevel(Level.FINE);
    }
}

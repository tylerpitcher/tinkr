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
package com.tylerpitcher.tinkr.step.log;

import com.tylerpitcher.tinkr.engine.spi.Step;

/**
 * Defines a step that writes a message to the application log.
 *
 * <p>Provides a factory method and options contract for configuring the log.</p>
 *
 * @see Step
 */
public sealed interface LogStep extends Step<LogStep.Options>
        permits DefaultLogStep {

    /**
     * The registered identity of the log step.
     */
    String IDENTITY = "log";

    @Override
    default Class<Options> optionsType() {
        return Options.class;
    }

    /**
     * Creates a new instance of the log step.
     *
     * @return a new log step
     */
    static LogStep create() {
        return new DefaultLogStep();
    }

    /**
     * Defines the options required to run a log step.
     */
    interface Options {

        /**
         * Returns the message to be written to the log.
         *
         * @return the log message
         */
        String message();

        /**
         * Creates a builder for configuring log step options.
         *
         * @return a new options builder
         */
        static OptionsBuilder builder() {
            return new DefaultOptionsBuilder();
        }
    }

    /**
     * Builds the options required to run a log step.
     */
    interface OptionsBuilder {

        /**
         * Sets the message to be written to the log.
         *
         * @param msg the log message
         * @return this builder
         */
        OptionsBuilder withMessage(String msg);

        /**
         * Builds the configured log step options.
         *
         * @return the configured options
         */
        Options build();
    }
}

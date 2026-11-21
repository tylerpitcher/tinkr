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

import com.tylerpitcher.tinkr.engine.sdk.PackageManager;
import com.tylerpitcher.tinkr.engine.sdk.Step;

public sealed interface LogStep extends Step<LogStep.Options>
        permits DefaultLogStep {

    @Override
    default String identity() {
        return "log";
    }

    @Override
    default Class<Options> optionsType() {
        return LogStep.Options.class;
    }

    interface Options {

        String message();

        static OptionsBuilder builder() {
            return new DefaultOptionsBuilder();
        }

    }

    interface OptionsBuilder {

        OptionsBuilder withMessage(String msg);

        Options build();

    }

    static LogStep create(PackageManager packageManager) {
        return new DefaultLogStep();
    }
}

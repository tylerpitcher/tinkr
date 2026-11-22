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
package com.tylerpitcher.tinkr.engine;

import com.tylerpitcher.tinkr.engine.sdk.Step;

public final class StepRunner {

    private StepRunner() {
    }

    public static <T> void run(Step<T> step, Object options) {
        Class<T> expectedOptions = step.optionsType();

        validateOptions(options, expectedOptions);

        T typedOptions = expectedOptions.cast(options);
        step.run(typedOptions);
    }

    static <T> void validateOptions(Object options, Class<T> expectedType) {
        if (expectedType == null) {
            throw new IllegalStateException("Step declared a null options type");
        }

        if (options == null) {
            throw new IllegalArgumentException("Options cannot be null");
        }

        if (!expectedType.isInstance(options)) {
            throw new IllegalArgumentException("Expected %s but received %s".formatted(
                    expectedType.getName(), options.getClass().getName()));
        }
    }
}

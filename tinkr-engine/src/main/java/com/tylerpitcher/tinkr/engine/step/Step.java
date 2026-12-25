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
package com.tylerpitcher.tinkr.engine.step;

/**
 * Defines a step within the Tinkr execution framework.
 *
 * <p>Implementations provide the execution logic and declare the options
 * required to configure the step.</p>
 *
 * @param <T> the type of options required to execute the step
 * @see OptionsTypeProvider
 */
public interface Step<T> extends OptionsTypeProvider<T> {

    /**
     * Runs the step using the supplied options.
     *
     * @param options the options used to configure the step
     */
    void run(T options);

}

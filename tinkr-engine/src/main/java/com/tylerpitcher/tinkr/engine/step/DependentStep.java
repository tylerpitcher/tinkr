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

import java.util.List;

/**
 * Defines a step that depends on other steps completing before it can run.
 *
 * <p>Implementations declare their dependencies by providing the classes
 * of the steps that must successfully complete before this step runs.</p>
 *
 * @param <T> the type of options required to run the step
 * @see Step
 */
public interface DependentStep<T> extends Step<T> {

    /**
     * Returns the steps that must successfully complete before this step
     * can run.
     *
     * @return the classes of the dependent step's prerequisites
     */
    List<Class<? extends Step<?>>> dependencies();

}

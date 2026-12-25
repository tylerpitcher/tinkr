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

import com.tylerpitcher.tinkr.engine.tool.ProjectTool;

/**
 * Provides access to registered steps within the Tinkr framework.
 *
 * <p>Resolves steps by their identity and the project tool they support.</p>
 *
 * @see Step
 * @see ProjectTool
 */
public interface StepRegistry {

    /**
     * Finds a step matching the specified identity and project tool.
     *
     * @param identity the identity of the step to find
     * @param projectTool the project tool associated with the step
     * @return the matching step
     */
    Step<?> find(String identity, ProjectTool projectTool);

}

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
 * A functional provider for supplying Tinkr execution steps.
 *
 * <p>Implementations supply a step appropriate for the specified project tool.</p>
 *
 * @see Step
 * @see ProjectTool
 */
@FunctionalInterface
public interface StepProvider {

    /**
     * Supplies a step for the specified project tool.
     *
     * @param projectTool the tool associated with the step
     * @return the supplied step
     */
    Step<?> supply(ProjectTool projectTool);

}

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
package com.tylerpitcher.tinkr.step;

import com.tylerpitcher.tinkr.engine.tool.ProjectTool;

import java.util.List;

/**
 * Defines the additional configuration options supported by a tool.
 *
 * <p>Implementations provide arguments that are should be passed directly to the project
 * tool during runs.</p>
 *
 * @see ProjectTool
 */
public interface ProjectToolOptions {

    /**
     * Returns the additional arguments supplied directly to the project tool.
     *
     * @return the project tool arguments
     */
    List<String> projectToolArgs();
}

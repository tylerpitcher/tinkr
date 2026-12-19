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
package com.tylerpitcher.tinkr.engine.tool;

/**
 * Identifies the project tool used to manage dependencies
 * and artifacts within the Tinkr execution framework.
 */
public enum ProjectTool {

    /**
     * Apache Maven.
     */
    MAVEN,

    /**
     * Helm package manager for Kubernetes applications.
     */
    HELM,

    /**
     * Node Package Manager (npm).
     */
    NPM,

    /**
     * Indicates that no project tool is required.
     */
    NONE;
}

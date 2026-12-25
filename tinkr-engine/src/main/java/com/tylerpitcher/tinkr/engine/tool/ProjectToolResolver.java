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

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Resolves the project tool associated with a project directory.
 *
 * <p>Project tools are identified by the presence of their respective
 * marker files in the project directory.</p>
 *
 * @see ProjectTool
 */
public final class ProjectToolResolver {

    private static final Logger LOG = Logger.getLogger(ProjectToolResolver.class.getName());

    private static final Map<ProjectTool, String> PROJECT_MARKERS = Map.of(
            ProjectTool.MAVEN, "pom.xml",
            ProjectTool.HELM, "Chart.yaml",
            ProjectTool.NPM, "package.json"
    );

    private ProjectToolResolver() {
    }

    /**
     * Resolves the project tool for the specified directory.
     *
     * @param dir the project directory to inspect
     * @return the detected project tool, or {@link ProjectTool#NONE}
     *         if no supported tool is found
     * @throws IllegalArgumentException if the path is null or is not a directory
     */
    public static ProjectTool resolve(Path dir) {
        if (dir == null || !Files.isDirectory(dir)) {
            throw new IllegalArgumentException("Project path must be an existing directory: " + dir);
        }

        LOG.info("Resolving project tool for: " + dir);
        for (ProjectTool tool : ProjectTool.values()) {
            if (hasProjectMarker(dir, tool)) {
                LOG.info("Detected " + tool + " project");
                return tool;
            }
        }

        LOG.info("No supported project tool detected");
        return ProjectTool.NONE;
    }

    static boolean hasProjectMarker(Path dir, ProjectTool tool) {
        String marker = PROJECT_MARKERS.get(tool);

        if (marker == null) {
            return false;
        }

        LOG.log(Level.FINEST, "Checking for " + tool);
        return Files.isRegularFile(dir.resolve(marker));
    }
}

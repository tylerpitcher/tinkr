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
package com.tylerpitcher.tinkr.cli.run;

import com.tylerpitcher.tinkr.engine.tool.ProjectTool;
import com.tylerpitcher.tinkr.engine.tool.ProjectToolResolver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import picocli.CommandLine;
import picocli.CommandLine.Option;

import java.nio.file.Path;
import java.util.Locale;

/**
 * Picocli mixin providing options for configuring the project tool.
 */
public final class ProjectToolMixin {

    static final Path PROJECT_DIR = Path.of(".");

    private static final Logger LOG = LoggerFactory.getLogger(ProjectToolMixin.class);

    /**
     * Project tool used to execute project operations.
     */
    @Option(
            names = {"-t", "--project-tool"},
            description = "Main tool of the project. Values: ${COMPLETION-CANDIDATES}",
            converter = ProjectToolConverter.class
    )
    private ProjectTool projectTool;

    /**
     * Creates the project tool options mixin.
     */
    public ProjectToolMixin() {
    }

    /**
     * Returns the configured project tool, automatically resolving it from the
     * current working directory if none was explicitly provided.
     *
     * <p>The resolved value is cached so that project tool detection only occurs
     * once.</p>
     *
     * @return the configured or automatically detected project tool
     */
    public ProjectTool projectTool() {
        if (projectTool == null) {
            LOG.info("Attempting automatic resolution for project tool");
            projectTool = ProjectToolResolver.resolve(PROJECT_DIR);
        }

        return projectTool;
    }

    /**
     * Converter for string values to {@link ProjectTool} enum values.
     */
    private static class ProjectToolConverter implements CommandLine.ITypeConverter<ProjectTool> {

        @Override
        public ProjectTool convert(String value) {
            String key = value.toUpperCase(Locale.ROOT);
            return ProjectTool.valueOf(key);
        }
    }
}

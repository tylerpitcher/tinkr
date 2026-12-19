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
import picocli.CommandLine;
import picocli.CommandLine.Option;

import java.util.Locale;

/**
 * Picocli mixin providing options for configuring the project tool.
 */
public final class ProjectToolMixin {

    /**
     * Project tool used to execute project operations.
     */
    @Option(
            names = {"-t", "--project-tool"},
            description = "Main tool of the project. Values: ${COMPLETION-CANDIDATES}",
            defaultValue = "NONE",
            converter = ProjectToolConverter.class,
            required = true
    )
    public ProjectTool projectTool;

    /**
     * Creates the project tool options mixin.
     */
    public ProjectToolMixin() {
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

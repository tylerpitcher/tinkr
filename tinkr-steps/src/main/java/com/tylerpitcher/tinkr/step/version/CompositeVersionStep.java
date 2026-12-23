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
package com.tylerpitcher.tinkr.step.version;

import com.tylerpitcher.tinkr.engine.tool.ProjectTool;

/**
 * Composite implementation of {@link VersionStep} that delegates version operations
 * to a project tool-specific step.
 *
 * <p>Resolves the appropriate version step based on the configured project tool.</p>
 */
final class CompositeVersionStep implements VersionStep {

    private final ProjectTool projectTool;

    CompositeVersionStep(ProjectTool projectTool) {
        this.projectTool = projectTool;
    }

    @Override
    public void run(Options options) {
        resolveStep().run(options);
    }

    VersionStep resolveStep() {
        if (projectTool == null) {
            throw new UnsupportedOperationException("Cannot resolve build step without a project tool");
        }

        return switch (projectTool) {
            case MAVEN -> new MavenVersionStep();
            case NPM -> new NpmVersionStep();
            default -> throw new UnsupportedOperationException(projectTool + " tool is not supported");
        };
    }
}

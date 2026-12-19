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
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Unit tests for {@link CompositeVersionStep}.
 */
class CompositeVersionStepTest {

    @Test
    void shouldResolveMavenVersionStep() {
        CompositeVersionStep composite = new CompositeVersionStep(ProjectTool.MAVEN);

        assertInstanceOf(MavenVersionStep.class, composite.resolveStep());
    }

    @Test
    void shouldResolveNpmVersionStep() {
        CompositeVersionStep composite = new CompositeVersionStep(ProjectTool.NPM);

        assertInstanceOf(NpmVersionStep.class, composite.resolveStep());
    }

    @Test
    void shouldThrowExceptionForNullProjectTool() {
        CompositeVersionStep composite = new CompositeVersionStep(null);

        assertThrows(
                UnsupportedOperationException.class,
                composite::resolveStep
        );
    }

    @Test
    void shouldThrowExceptionForUnsupportedProjectTool() {
        CompositeVersionStep composite = new CompositeVersionStep(ProjectTool.NONE);

        assertThrows(
                UnsupportedOperationException.class,
                composite::resolveStep
        );
    }
}

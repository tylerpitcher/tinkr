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

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Unit tests for {@link ProjectToolResolver}.
 */
class ProjectToolResolverTest {

    @TempDir
    private Path dir;

    @Test
    void resolveShouldReturnMavenWhenPomExists() throws IOException {
        Files.createFile(dir.resolve("pom.xml"));

        assertEquals(ProjectTool.MAVEN, ProjectToolResolver.resolve(dir));
    }

    @Test
    void resolveShouldReturnHelmWhenChartExists() throws IOException {
        Files.createFile(dir.resolve("Chart.yaml"));

        assertEquals(ProjectTool.HELM, ProjectToolResolver.resolve(dir));
    }

    @Test
    void resolveShouldReturnNpmWhenPackageJsonExists() throws IOException {
        Files.createFile(dir.resolve("package.json"));

        assertEquals(ProjectTool.NPM, ProjectToolResolver.resolve(dir));
    }

    @Test
    void resolveShouldReturnNoneWhenNoProjectMarkerExists() {
        assertEquals(ProjectTool.NONE, ProjectToolResolver.resolve(dir));
    }

    @Test
    void resolveShouldThrowWhenDirectoryIsNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> ProjectToolResolver.resolve(null)
        );
    }

    @Test
    void resolveShouldThrowWhenPathDoesNotExist() {
        Path nonexistent = dir.resolve("nonexistent");

        assertThrows(
                IllegalArgumentException.class,
                () -> ProjectToolResolver.resolve(nonexistent)
        );
    }

    @Test
    void resolveShouldThrowWhenPathIsNotDirectory() throws IOException {
        Path file = Files.createFile(dir.resolve("project.txt"));

        assertThrows(
                IllegalArgumentException.class,
                () -> ProjectToolResolver.resolve(file)
        );
    }

    @Test
    void resolveShouldReturnFirstMatchingTool() throws IOException {
        Files.createFile(dir.resolve("pom.xml"));
        Files.createFile(dir.resolve("package.json"));

        assertEquals(ProjectTool.MAVEN, ProjectToolResolver.resolve(dir));
    }
}

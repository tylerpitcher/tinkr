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
package com.tylerpitcher.tinkr.step.process;

import java.io.IOException;

/**
 * Runs external operating-system processes.
 */
final class ProcessRunner {

    /**
     * Runs the specified command.
     *
     * @param command the command to run
     */
    void run(String command) {
        try {
            Process process = new ProcessBuilder(command.split(" "))
                    .inheritIO()
                    .start();

            int exitCode = process.waitFor();

            if (exitCode != 0) {
                throw new IllegalStateException("Command failed with exit code: " + exitCode);
            }
        } catch (IOException exception) {
            throw new IllegalStateException("Failed to start process: " + command, exception);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Command run interrupted", exception);
        }
    }
}

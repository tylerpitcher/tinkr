package com.tylerpitcher.tinkr.step;

import java.io.IOException;

/**
 * Runs external operating-system processes.
 */
public final class ProcessRunner {

    /**
     * Runs the specified command.
     *
     * @param command the command to run
     */
    public void run(String command) {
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

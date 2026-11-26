package com.tylerpitcher.tinkr.step;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Unit tests for {@link ProcessRunner}.
 */
class ProcessRunnerTest {

    private final ProcessRunner processRunner = new ProcessRunner();

    @Test
    void shouldRunCommand() {
        assertDoesNotThrow(() -> processRunner.run("echo hello"));
    }

    @Test
    void shouldThrowExceptionWhenCommandFails() {
        assertThrows(
                IllegalStateException.class,
                () -> processRunner.run("false")
        );
    }

    @Test
    void shouldThrowExceptionWhenCommandDoesNotExist() {
        assertThrows(
                IllegalStateException.class,
                () -> processRunner.run("nonexistent-command")
        );
    }
}

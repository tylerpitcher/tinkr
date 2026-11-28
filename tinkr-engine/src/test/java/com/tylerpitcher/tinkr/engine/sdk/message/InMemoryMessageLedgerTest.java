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
package com.tylerpitcher.tinkr.engine.sdk.message;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

/**
 * Unit tests for {@link InMemoryMessageLedger}.
 */
class InMemoryMessageLedgerTest {

    private InMemoryMessageLedger ledger;

    @BeforeEach
    void setUp() {
        ledger = new InMemoryMessageLedger();
    }

    @Test
    void writeShouldStoreMessage() {
        ledger.write("key", "message");

        assertEquals(Optional.of("message"), ledger.read("key"));
    }

    @Test
    void writeShouldRejectNullKey() {
        assertThrows(IllegalArgumentException.class,
                () -> ledger.write(null, "message"));
    }

    @Test
    void writeShouldRejectBlankKey() {
        assertThrows(IllegalArgumentException.class,
                () -> ledger.write(" ", "message"));
    }

    @Test
    void writeShouldRejectNullMessage() {
        assertThrows(IllegalArgumentException.class,
                () -> ledger.write("key", null));
    }

    @Test
    void writeShouldRejectBlankMessage() {
        assertThrows(IllegalArgumentException.class,
                () -> ledger.write("key", " "));
    }

    @Test
    void writeShouldRejectDuplicateKey() {
        ledger.write("key", "first message");

        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> ledger.write("key", "second message"));

        assertEquals(
                "A message already exists for the key 'key'",
                exception.getMessage());
    }

    @Test
    void writeShouldPreserveOriginalMessageWhenDuplicateKeyIsWritten() {
        ledger.write("key", "first message");

        assertThrows(
                IllegalStateException.class,
                () -> ledger.write("key", "second message"));

        assertEquals(Optional.of("first message"), ledger.read("key"));
    }

    @Test
    void readShouldReturnEmptyWhenKeyDoesNotExist() {
        assertEquals(Optional.empty(), ledger.read("missing"));
    }

    @Test
    void readShouldRejectNullKey() {
        assertThrows(IllegalArgumentException.class,
                () -> ledger.read(null));
    }

    @Test
    void readShouldRejectBlankKey() {
        assertThrows(IllegalArgumentException.class,
                () -> ledger.read(" "));
    }

    @Test
    void containsShouldReturnTrueWhenKeyExists() {
        ledger.write("key", "message");

        assertTrue(ledger.contains("key"));
    }

    @Test
    void containsShouldReturnFalseWhenKeyDoesNotExist() {
        assertFalse(ledger.contains("missing"));
    }

    @Test
    void containsShouldRejectNullKey() {
        assertThrows(IllegalArgumentException.class,
                () -> ledger.contains(null));
    }

    @Test
    void containsShouldRejectBlankKey() {
        assertThrows(IllegalArgumentException.class,
                () -> ledger.contains(" "));
    }

    @Test
    void writeShouldAllowDifferentKeys() {
        ledger.write("first", "first message");
        ledger.write("second", "second message");

        assertEquals(Optional.of("first message"), ledger.read("first"));
        assertEquals(Optional.of("second message"), ledger.read("second"));
    }
}

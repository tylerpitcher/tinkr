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

import java.util.Optional;

/**
 * Provides a shared ledger for publishing and retrieving messages.
 *
 * <p>Messages are recorded against unique keys and remain available for the
 * lifetime of the ledger. Once recorded, a message cannot be overwritten or
 * removed.
 */
public interface MessageLedger {

    /**
     * The shared message ledger instance.
     */
    MessageLedger INSTANCE = new InMemoryMessageLedger();

    /**
     * Records a message under the specified key.
     *
     * @param key the unique key used to identify the message
     * @param message the message to record
     * @throws IllegalArgumentException if the key or message is null or blank
     * @throws IllegalStateException if a message already exists for the key
     */
    void write(String key, String message);

    /**
     * Retrieves the message associated with the specified key.
     *
     * @param key the key identifying the message
     * @return an {@link Optional} containing the message, or empty if no
     *         message exists for the key
     * @throws IllegalArgumentException if the key is null or blank
     */
    Optional<String> read(String key);

    /**
     * Checks whether a message has been recorded under the specified key.
     *
     * @param key the key identifying the message
     * @return {@code true} if a message exists for the key; {@code false}
     *         otherwise
     * @throws IllegalArgumentException if the key is null or blank
     */
    boolean contains(String key);
}

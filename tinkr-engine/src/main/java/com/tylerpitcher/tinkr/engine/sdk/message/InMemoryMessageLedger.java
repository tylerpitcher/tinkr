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

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * In-memory implementation of {@link MessageLedger} backed by a concurrent map.
 *
 * <p>Messages are stored for the lifetime of the instance and cannot be
 * overwritten once written. This implementation is thread-safe.
 */
final class InMemoryMessageLedger implements MessageLedger {

    private final Map<String, String> messages = new ConcurrentHashMap<>();

    @Override
    public void write(String key, String message) {
        validateKey(key);

        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("Message cannot be null or blank");
        }

        String prev = messages.putIfAbsent(key, message);
        if (prev != null) {
            throw new IllegalStateException("A message already exists for the key '%s'".formatted(key));
        }
    }

    @Override
    public Optional<String> read(String key) {
        validateKey(key);
        return Optional.ofNullable(messages.get(key));
    }

    @Override
    public boolean contains(String key) {
        validateKey(key);
        return messages.containsKey(key);
    }

    private static void validateKey(String key) {
        if (key == null || key.isBlank()) {
            throw new IllegalArgumentException("Key cannot be null or blank");
        }
    }
}

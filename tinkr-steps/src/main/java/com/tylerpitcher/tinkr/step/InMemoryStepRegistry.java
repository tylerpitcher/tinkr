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
package com.tylerpitcher.tinkr.step;

import com.tylerpitcher.tinkr.engine.sdk.ModifiableStepRegistry;
import com.tylerpitcher.tinkr.engine.sdk.PackageManager;
import com.tylerpitcher.tinkr.engine.sdk.Step;
import com.tylerpitcher.tinkr.engine.sdk.StepProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * In-memory implementation of {@link ModifiableStepRegistry}.
 *
 * <p>Stores step providers in a map and resolves steps by their registered identity.</p>
 */
final class InMemoryStepRegistry implements ModifiableStepRegistry {

    private static final Logger LOG = LoggerFactory.getLogger(InMemoryStepRegistry.class);

    private final Map<String, StepProvider> providers = new HashMap<>();

    @Override
    public Step<?> find(String identity, PackageManager packageManager) {
        return Optional.ofNullable(providers.get(identity))
                .orElseThrow(() -> new IllegalArgumentException("Unknown step identity of " + identity))
                .supply(packageManager);
    }

    @Override
    public ModifiableStepRegistry addProvider(String identity, StepProvider provider) {
        validateIdentity(identity);

        if (provider == null) {
            throw new IllegalArgumentException("Step provider cannot be null");
        }

        StepProvider previous = providers.put(identity, provider);
        if (previous != null) {
            LOG.warn("Overwriting existing step provider for '{}'", identity);
        }

        return this;
    }

    @Override
    public ModifiableStepRegistry removeProvider(String identity) {
        validateIdentity(identity);

        StepProvider removed = providers.remove(identity);
        if (removed == null) {
            LOG.warn("Could not remove provider for '{}' because it was not found", identity);
        }

        return this;
    }

    @Override
    public boolean isEmpty() {
        return providers.isEmpty();
    }

    private static void validateIdentity(String identity) {
        if (identity == null || identity.isBlank()) {
            throw new IllegalArgumentException("Identity cannot be null or blank");
        }
    }
}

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
package com.tylerpitcher.tinkr.cli;

import picocli.CommandLine.IVersionProvider;

/**
 * Provides the implementation version of the Tinkr CLI for Picocli.
 *
 * <p>Falls back to {@code unknown} when the implementation version
 * is unavailable.</p>
 */
public final class TinkrCliVersionProvider implements IVersionProvider {

    /**
     * Creates the Tinkr CLI version provider.
     */
    public TinkrCliVersionProvider() {
    }

    @Override
    public String[] getVersion() {
        String version = TinkrCliVersionProvider.class.getPackage()
                .getImplementationVersion();

        return new String[]{resolveVersion(version)};
    }

    static String resolveVersion(String version) {
        if (version == null || version.isBlank()) {
            return "unknown";
        }

        return version;
    }
}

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

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for {@link TinkrCliVersionProvider}.
 */
class TinkrCliVersionProviderTest {

    @Test
    void resolveVersionShouldReturnUnknownWhenVersionIsNull() {
        assertEquals("unknown", TinkrCliVersionProvider.resolveVersion(null));
    }

    @Test
    void resolveVersionShouldReturnUnknownWhenVersionIsBlank() {
        assertEquals("unknown", TinkrCliVersionProvider.resolveVersion(" "));
    }

    @Test
    void resolveVersionShouldReturnConfiguredVersion() {
        assertEquals("1.0.0", TinkrCliVersionProvider.resolveVersion("1.0.0"));
    }

    @Test
    void getVersionShouldReturnUnknownWhenImplementationVersionIsUnavailable() {
        TinkrCliVersionProvider provider = new TinkrCliVersionProvider();

        String implementationVersion = TinkrCliVersionProvider.class
                .getPackage()
                .getImplementationVersion();

        if (implementationVersion == null || implementationVersion.isBlank()) {
            assertArrayEquals(
                    new String[] {"unknown"},
                    provider.getVersion()
            );
        } else {
            assertArrayEquals(
                    new String[] {implementationVersion},
                    provider.getVersion()
            );
        }
    }

    @Test
    void getVersionShouldReturnSingleVersionValue() {
        TinkrCliVersionProvider provider = new TinkrCliVersionProvider();

        assertEquals(1, provider.getVersion().length);
    }
}

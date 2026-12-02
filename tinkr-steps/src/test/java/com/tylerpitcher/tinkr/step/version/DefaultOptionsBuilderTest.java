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
package com.tylerpitcher.tinkr.step.version;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

/**
 * Unit tests for {@link DefaultOptionsBuilder}.
 */
class DefaultOptionsBuilderTest {

    @Test
    void shouldBuildOptionsWithNullVersionByDefault() {
        VersionStep.Options options = new DefaultOptionsBuilder().build();

        assertNull(options.version());
    }

    @Test
    void shouldBuildOptionsWithSpecifiedVersion() {
        VersionStep.Options options = new DefaultOptionsBuilder()
                .withVersion("1.2.3")
                .build();

        assertEquals("1.2.3", options.version());
    }

    @Test
    void shouldReturnSameBuilderWhenSettingVersion() {
        DefaultOptionsBuilder builder = new DefaultOptionsBuilder();

        assertSame(builder, builder.withVersion("1.2.3"));
    }

    @Test
    void shouldUseMostRecentlySpecifiedVersion() {
        VersionStep.Options options = new DefaultOptionsBuilder()
                .withVersion("1.2.3")
                .withVersion("2.0.0")
                .build();

        assertEquals("2.0.0", options.version());
    }
}

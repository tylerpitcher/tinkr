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

/**
 * Default implementation of {@link VersionStep.OptionsBuilder}.
 *
 * <p>Builds version configuration options and creates an immutable
 * {@link VersionStep.Options} instance.</p>
 */
final class DefaultOptionsBuilder implements VersionStep.OptionsBuilder {

    private String version;

    @Override
    public VersionStep.OptionsBuilder withVersion(String version) {
        this.version = version;
        return this;
    }

    @Override
    public VersionStep.Options build() {
        return new DefaultOptions(version);
    }
}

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
package com.tylerpitcher.tinkr.step.build;

import java.util.ArrayList;
import java.util.List;

/**
 * Default implementation of {@link BuildStep.OptionsBuilder}.
 *
 * <p>Accumulates build configuration options and creates an immutable
 * {@link BuildStep.Options} instance.</p>
 */
final class DefaultOptionsBuilder implements BuildStep.OptionsBuilder {

    private boolean publish = true;

    private final List<String> profiles = new ArrayList<>();

    private final List<String> propertyArgs = new ArrayList<>();

    private final List<String> packageManagerArgs = new ArrayList<>();

    @Override
    public BuildStep.OptionsBuilder withPublish(boolean publish) {
        this.publish = publish;
        return this;
    }

    @Override
    public BuildStep.OptionsBuilder withProfiles(List<String> profiles) {
        if (profiles != null) {
            this.profiles.addAll(profiles);
        }
        return this;
    }

    @Override
    public BuildStep.OptionsBuilder withPropertyArgs(List<String> propertyArgs) {
        if (propertyArgs != null) {
            this.propertyArgs.addAll(propertyArgs);
        }
        return this;
    }

    @Override
    public BuildStep.OptionsBuilder withPackageManagerArgs(List<String> packageManagerArgs) {
        if (packageManagerArgs != null) {
            this.packageManagerArgs.addAll(packageManagerArgs);
        }
        return this;
    }

    @Override
    public BuildStep.Options build() {
        return new DefaultOptions(publish, profiles, propertyArgs, packageManagerArgs);
    }
}

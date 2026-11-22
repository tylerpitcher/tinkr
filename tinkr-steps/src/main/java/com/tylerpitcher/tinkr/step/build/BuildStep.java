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

import com.tylerpitcher.tinkr.engine.sdk.PackageManager;
import com.tylerpitcher.tinkr.engine.sdk.Step;

import java.util.List;

public sealed interface BuildStep extends Step<BuildStep.Options>
    permits CommandBuildStep, CompositeBuildStep {

    String IDENTITY = "build";

    @Override
    default Class<Options> optionsType() {
        return Options.class;
    }

    static BuildStep create(PackageManager packageManager) {
        return new CompositeBuildStep(packageManager);
    }

    interface Options {

        boolean publish();

        List<String> profiles();

        List<String> propertyArgs();

        List<String> packageManagerArgs();

        static OptionsBuilder builder() {
            return new DefaultOptionsBuilder();
        }
    }

    interface OptionsBuilder {

        OptionsBuilder withPublish(boolean publish);

        OptionsBuilder withProfiles(List<String> profiles);

        OptionsBuilder withPropertyArgs(List<String> propertyArgs);

        OptionsBuilder withPackageManagerArgs(List<String> packageManagerArgs);

        Options build();

    }
}

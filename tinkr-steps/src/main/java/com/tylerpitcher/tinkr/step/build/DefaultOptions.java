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

import java.util.List;

/**
 * Default implementation of {@link BuildStep.Options}.
 *
 * @param publish whether the build should publish its artifacts
 * @param profiles the build profiles to activate
 * @param propertyArgs the additional property arguments supplied to the build
 * @param packageManagerArgs the additional arguments supplied to the package manager
 */
record DefaultOptions(boolean publish, List<String> profiles, List<String> propertyArgs,
                      List<String> packageManagerArgs) implements BuildStep.Options {

    DefaultOptions {
        profiles = List.copyOf(profiles);
        propertyArgs = List.copyOf(propertyArgs);
        packageManagerArgs = List.copyOf(packageManagerArgs);
    }
}

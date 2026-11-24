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
import com.tylerpitcher.tinkr.step.build.BuildStep;
import com.tylerpitcher.tinkr.step.log.LogStep;

public final class CatalogRegistries {

    private CatalogRegistries() {
    }

    public static ModifiableStepRegistry empty() {
        return new InMemoryStepRegistry();
    }

    public static ModifiableStepRegistry loaded() {
        return new InMemoryStepRegistry()
                .addProvider(LogStep.IDENTITY, _ -> LogStep.create())
                .addProvider(BuildStep.IDENTITY, BuildStep::create);
    }
}

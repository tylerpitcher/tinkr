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

import java.util.regex.Pattern;

/**
 * Utility for validating semantic version strings.
 */
final class VersionValidator {

    private static final String NUMERIC_IDENTIFIER = "(?:0|[1-9][0-9]*)";

    private static final String PRERELEASE_IDENTIFIER =
            "(?:0|[1-9][0-9]*|[0-9]*[a-zA-Z-][0-9a-zA-Z-]*)";

    private static final Pattern SEMVER_PATTERN = Pattern.compile(
            "^" + NUMERIC_IDENTIFIER
                    + "\\." + NUMERIC_IDENTIFIER
                    + "\\." + NUMERIC_IDENTIFIER
                    + "(?:-" + PRERELEASE_IDENTIFIER
                    + "(?:\\." + PRERELEASE_IDENTIFIER + ")*+)?"
                    + "(?:\\+[0-9a-zA-Z-]+(?:\\.[0-9a-zA-Z-]+)*+)?$"
    );

    private VersionValidator() {
    }

    static void validate(String version) {
        if (version == null || version.isBlank()) {
            throw new IllegalArgumentException("Version cannot be null or blank");
        }

        if (!SEMVER_PATTERN.matcher(version).matches()) {
            throw new IllegalArgumentException("Invalid semantic version: " + version);
        }
    }
}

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

import java.util.Date;
import java.util.logging.LogRecord;
import java.util.logging.SimpleFormatter;

/**
 * Formats log records with a timestamp, level, and message on a single line.
 */
final class LogFormatter extends SimpleFormatter {

    private static final String LOG_FORMAT = "%1$tT %2$-5s %3$s%n";

    @Override
    public synchronized String format(LogRecord record) {
        return String.format(
                LOG_FORMAT,
                new Date(record.getMillis()),
                record.getLevel(),
                formatMessage(record)
        );
    }
}

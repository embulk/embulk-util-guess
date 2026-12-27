/*
 * Copyright 2026 The Embulk project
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

package org.embulk.util.guess.timeformat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

public class TestGuessZonePicker {
    @ParameterizedTest
    @CsvSource({
            "'Z', '', 'Z'",
            "' Z', ' ', 'Z'",
            "'+09', '', '+09'",
            "' -0730', ' ', '-0730'",
            "'+05:30', '', '+05:30'",
            "'A', '', ''",
            "'UT', '', ''",
            "' UTC', ' ', ''",
    })
    public void testZonePicking(final String text, final String zoneSpace, final String zoneOff) {
        final GuessZonePicker picker = GuessZonePicker.from(text);
        assertNotNull(picker);
        assertEquals(zoneSpace, picker.getZoneSpace());
        assertEquals(zoneOff, picker.getZoneOff());
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "  UTC", "UTC ", "utc", "ABCD", "09:00", "+9", "+09:3", "-123", "Zextra"})
    public void testInvalidZone(final String text) {
        assertNull(GuessZonePicker.from(text));
    }
}

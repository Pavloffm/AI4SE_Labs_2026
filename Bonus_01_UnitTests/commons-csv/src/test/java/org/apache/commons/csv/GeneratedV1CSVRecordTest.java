/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *   https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */

package org.apache.commons.csv;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;

/**
 * Tests comment presence and preservation of caller-owned maps.
 */
class GeneratedV1CSVRecordTest {

    @Test
    void testCommentPresenceDistinguishesNullFromEmpty() {
        assertFalse(new CSVRecord(null, new String[] { "value" }, null, 1, 0, 0).hasComment());
        assertTrue(new CSVRecord(null, new String[] { "value" }, "", 1, 0, 0).hasComment());
        assertTrue(new CSVRecord(null, new String[] { "value" }, "note", 1, 0, 0).hasComment());
    }

    @Test
    void testPutInWithoutHeadersReturnsUnchangedCallerMap() {
        final CSVRecord record = new CSVRecord(null, new String[] { "value" }, null, 1, 0, 0);
        final Map<String, String> destination = new LinkedHashMap<>();
        destination.put("existing", "retained");
        assertSame(destination, record.putIn(destination));
        assertEquals(Collections.singletonMap("existing", "retained"), destination);
    }
}

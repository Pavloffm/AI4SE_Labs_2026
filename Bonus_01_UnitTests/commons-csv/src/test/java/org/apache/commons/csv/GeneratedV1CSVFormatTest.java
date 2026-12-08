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

import java.io.StringReader;

import org.junit.jupiter.api.Test;

/**
 * Tests the exact escaped representation of a multi-character delimiter in reader input.
 */
class GeneratedV1CSVFormatTest {

    @Test
    void testReaderEscapesEveryCharacterOfDelimiter() throws Exception {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setDelimiter("||").setQuote(null).setEscape('\\').setQuoteMode(QuoteMode.NONE).get();
        final StringBuilder output = new StringBuilder();
        try (StringReader input = new StringReader("a||b")) {
            format.print(input, output, true);
        }
        assertEquals("a\\|\\|b", output.toString());
    }
}

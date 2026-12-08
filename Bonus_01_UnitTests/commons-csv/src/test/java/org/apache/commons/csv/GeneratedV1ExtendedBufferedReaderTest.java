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

import static org.apache.commons.io.IOUtils.EOF;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.StringReader;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;

/**
 * Tests byte-counting boundaries and reader state with independently specified expectations.
 */
class GeneratedV1ExtendedBufferedReaderTest {

    @Test
    void testBulkReadTracksOnlyRequestedSlice() throws Exception {
        try (ExtendedBufferedReader reader = new ExtendedBufferedReader(new ChunkedReader("A\uD83D\uDE00\r\nZ"), StandardCharsets.UTF_16, true)) {
            final char[] buffer = { 'x', 'x', 'x', 'x', 'x', 'x', 'x', 'x' };
            assertEquals(6, reader.read(buffer, 1, 6));
            assertArrayEquals(new char[] { 'x', 'A', '\uD83D', '\uDE00', '\r', '\n', 'Z', 'x' }, buffer);
            assertEquals(12, reader.getBytesRead());
            assertEquals(6, reader.getPosition());
            assertEquals('Z', reader.getLastChar());
            assertEquals(2, reader.getLineNumber());
        }
    }

    @Test
    void testCarriageReturnAtEndCountsOneLine() throws Exception {
        try (ExtendedBufferedReader reader = new ExtendedBufferedReader(new StringReader("a\r"))) {
            assertEquals('a', reader.read());
            assertEquals('\r', reader.read());
            assertEquals(1, reader.getLineNumber());
            assertEquals(EOF, reader.read());
            assertEquals(1, reader.getLineNumber());
            assertEquals(EOF, reader.read());
            assertEquals(1, reader.getLineNumber());
        }
    }

    @Test
    void testEmptyTrackedReaderDoesNotCountEofAsBytes() throws Exception {
        try (ExtendedBufferedReader reader = new ExtendedBufferedReader(new StringReader(""), StandardCharsets.UTF_8, true)) {
            final char[] buffer = { 'x' };
            assertEquals(EOF, reader.read(buffer, 0, 1));
            assertArrayEquals(new char[] { 'x' }, buffer);
            assertEquals(0, reader.getBytesRead());
            assertEquals(EOF, reader.getLastChar());
        }
    }

    @Test
    void testUnpairedLowSurrogateIsRejected() throws Exception {
        try (ExtendedBufferedReader reader = new ExtendedBufferedReader(new StringReader("\uDC00"), StandardCharsets.UTF_8, true)) {
            assertThrows(CharacterCodingException.class, reader::read);
        }
        try (ExtendedBufferedReader reader = new ExtendedBufferedReader(new StringReader("a\uDC00"), StandardCharsets.UTF_8, true)) {
            assertThrows(CharacterCodingException.class, () -> reader.read(new char[2], 0, 2));
        }
    }

    @Test
    void testUtf16SupplementaryCharacterExcludesRepeatedBom() throws Exception {
        try (ExtendedBufferedReader reader = new ExtendedBufferedReader(new StringReader("A\uD83D\uDE00"), StandardCharsets.UTF_16, true)) {
            assertEquals('A', reader.read());
            assertEquals(2, reader.getBytesRead());
            assertEquals('\uD83D', reader.read());
            assertEquals(2, reader.getBytesRead());
            assertEquals('\uDE00', reader.read());
            assertEquals(6, reader.getBytesRead());
            assertEquals(3, reader.getPosition());
            assertEquals(EOF, reader.read());
            assertEquals(6, reader.getBytesRead());
        }
    }
}

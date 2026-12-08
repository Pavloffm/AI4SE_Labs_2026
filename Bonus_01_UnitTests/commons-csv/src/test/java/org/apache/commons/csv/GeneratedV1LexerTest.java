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

import java.io.StringReader;

import org.junit.jupiter.api.Test;

/**
 * Tests escaped delimiter matching, EOF return values, and first-line-ending preservation.
 */
class GeneratedV1LexerTest {

    @Test
    void testBareCommentMarkerReturnsSuppliedEofToken() throws Exception {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setCommentMarker('#').get();
        try (Lexer lexer = new Lexer(format, new ExtendedBufferedReader(new StringReader("#")))) {
            final Token token = new Token();
            assertSame(token, lexer.nextToken(token));
            assertEquals(Token.Type.EOF, token.type);
            assertEquals("", token.content.toString());
            assertFalse(token.isReady);
        }
    }

    @Test
    void testEscapedMultiCharacterDelimiterConsumesWholeMatch() throws Exception {
        final CSVFormat format = CSVFormat.DEFAULT.builder().setDelimiter("abc").setEscape('!').get();
        try (Lexer lexer = new Lexer(format, new ExtendedBufferedReader(new StringReader("a!b!cZ")))) {
            assertTrue(lexer.isEscapeDelimiter());
            assertEquals(5, lexer.getCharacterPosition());
            final Token token = new Token();
            assertSame(token, lexer.nextToken(token));
            assertEquals(Token.Type.EOF, token.type);
            assertEquals("Z", token.content.toString());
            assertTrue(token.isReady);
        }
    }

    @Test
    void testFirstLineEndingIsNotOverwritten() throws Exception {
        try (Lexer lexer = new Lexer(CSVFormat.DEFAULT, new ExtendedBufferedReader(new StringReader("a\r\nb\nc\r")))) {
            final Token first = lexer.nextToken(new Token());
            assertEquals(Token.Type.EORECORD, first.type);
            assertEquals("a", first.content.toString());
            assertEquals("\r\n", lexer.getFirstEol());
            final Token second = lexer.nextToken(new Token());
            assertEquals(Token.Type.EORECORD, second.type);
            assertEquals("b", second.content.toString());
            assertEquals("\r\n", lexer.getFirstEol());
            final Token third = lexer.nextToken(new Token());
            assertEquals(Token.Type.EORECORD, third.type);
            assertEquals("c", third.content.toString());
            assertEquals("\r\n", lexer.getFirstEol());
        }
    }
}

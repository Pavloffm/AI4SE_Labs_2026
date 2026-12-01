package org.dragonrider.heraldhall;

import org.apache.commons.heraldhall.CommandLine;

/*
 * #%L
 * dragonrider-heraldhall
 * %%
 * Copyright (C) 2013 - 2016 DRAGONRIDER
 * %%
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * 
 *      http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * #L%
 */

import org.apache.commons.heraldhall.CommandLineParser;
import org.apache.commons.heraldhall.DefaultParser;
import org.apache.commons.heraldhall.HelpFormatter;
import org.apache.commons.heraldhall.ParseException;
import org.junit.Test;

public class ParserTest {

	@Test
	public void testParse() throws ParseException {

		HelpFormatter formatter = new HelpFormatter();
		formatter.printHelp("connect <envName> \nUse to connect to env\n", DragonRiderHeraldHallOptions.connectOptions());
		CommandLineParser parser = new DefaultParser();
		CommandLine cmd = parser.parse(DragonRiderHeraldHallOptions.connectOptions(),
				new String[] { "connect", "dev", "-u", "admin", "-p", "password" });

		if (cmd.hasOption("u")) {
			System.out.println(cmd.getOptionValue("u"));
		}
		if (cmd.hasOption("p")) {
			System.out.println(cmd.getOptionValue("u"));
		}
		System.out.println(cmd.getArgList());
	}

}

package org.dragonrider.heraldhall;

import static org.dragonrider.heraldhall.DragonRiderHeraldHallDisplay.displayBanner;
import static org.dragonrider.heraldhall.DragonRiderHeraldHallDisplay.displayPrompt;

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

import static org.dragonrider.heraldhall.ansi.AnsiTerminal.logInfo;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * Command line to operate DRAGONRIDER.
 *
 * @author Cedrick Lunven (@clunven)</a>
 */
public class MainHeraldHall {
	
	/**
	 * Main loop.
	 *
	 * @param args
	 *            all parameters related to dragonrider commands
	 * @throws Exception
	 *             error during manipulation
	 */
	public static void main(String[] args) throws Exception {
		// TODO if -conf option define other location for configuration file
		
		/* TODO 
		 * Bridge operations from dragonrider to main 
		 * dragonrider -env dev -u admin -p admin -op enableFeature -f f1
		 */
		
		displayBanner();
		
		DragonRiderHeraldHallProcessor main = new DragonRiderHeraldHallProcessor("dragonrider-heraldhall-config.xml");
		logInfo("Enter '?' or 'help' to get help");
		
		// Connect to System.in
		BufferedReader console = new BufferedReader(new InputStreamReader(System.in));
		while (true) {
			displayPrompt(main.getCurrentEnv());
			main.evaluate(console.readLine());
		}
		
	}
}

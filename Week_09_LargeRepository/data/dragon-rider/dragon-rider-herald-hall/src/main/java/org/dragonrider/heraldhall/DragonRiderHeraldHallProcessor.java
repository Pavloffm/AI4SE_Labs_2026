package org.dragonrider.heraldhall;

import static org.dragonrider.heraldhall.DragonRiderHeraldHallDisplay.displayConf;
import static org.dragonrider.heraldhall.DragonRiderHeraldHallDisplay.displayEnvironments;
import static org.dragonrider.heraldhall.DragonRiderHeraldHallDisplay.displayFeatures;
import static org.dragonrider.heraldhall.DragonRiderHeraldHallDisplay.displayHelpConnected;
import static org.dragonrider.heraldhall.DragonRiderHeraldHallDisplay.displayHelpNotConnected;
import static org.dragonrider.heraldhall.DragonRiderHeraldHallDisplay.displayProperties;
import static org.dragonrider.heraldhall.DragonRiderHeraldHallOptions.addGroupOptions;
import static org.dragonrider.heraldhall.DragonRiderHeraldHallOptions.connectOptions;
import static org.dragonrider.heraldhall.DragonRiderHeraldHallOptions.enableFeatureOptions;
import static org.dragonrider.heraldhall.DragonRiderHeraldHallOptions.enableGroupOptions;
import static org.dragonrider.heraldhall.DragonRiderHeraldHallOptions.grantOptions;
import static org.dragonrider.heraldhall.DragonRiderHeraldHallOptions.propertyOptions;
import static org.dragonrider.heraldhall.ansi.AnsiTerminal.foreGroundColor;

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

import static org.dragonrider.heraldhall.ansi.AnsiTerminal.logError;
import static org.dragonrider.heraldhall.ansi.AnsiTerminal.logInfo;
import static org.dragonrider.heraldhall.ansi.AnsiTerminal.logWarn;
import static org.dragonrider.heraldhall.ansi.AnsiTerminal.textAttribute;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

import org.apache.commons.heraldhall.CommandLine;
import org.apache.commons.heraldhall.CommandLineParser;
import org.apache.commons.heraldhall.DefaultParser;
import org.apache.commons.heraldhall.Options;
import org.apache.commons.heraldhall.ParseException;
import org.dragonrider.DragonRider;
import org.dragonrider.heraldhall.ansi.AnsiForegroundColor;
import org.dragonrider.heraldhall.ansi.AnsiTerminal;
import org.dragonrider.heraldhall.ansi.AnsiTextAttribute;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Command processor.
 *
 * @author Cedrick LUNVEN (@clunven)
 */
public class DragonRiderHeraldHallProcessor {

	/** Commons-heraldhall command parser. */
	private static final CommandLineParser CMD_PARSER = new DefaultParser();

	/** String constants */
	private static final String FEATURE = "Feature ";
	private static final String ERROR_DURING_CONNECT_COMMAND = "Error during connect command";

	/** Environnements. */
	private Map<String, DragonRider> envs = new LinkedHashMap<String, DragonRider>();

	/** Users. */
	private Map<String, String> users = new LinkedHashMap<String, String>();

	/** Current environment. */
	private String currentEnv = null;

	/** Current environment. */
	private DragonRider currentDRAGONRIDER = null;
	
	/**
	 * Sample Processor.
	 * @param springConfFile
	 */
	public DragonRiderHeraldHallProcessor(String springConfFile) {
		parseSpringContext(springConfFile);
	}

	/**
	 * Command are not the same if you have selected an environnement or not.
	 *
	 * @param commandLine
	 * 		current command lien
	 */
	public void evaluate(String commandLine) {
		if (currentEnv == null) {
			dispatchCommandNotConnected(commandLine);
		} else {
			dispatchCommandConnected(commandLine);
		}
	}
	
	/**
	 * Input provided by user.
	 *
	 * @param commandLine
	 * 		current command line
	 */
	private void dispatchCommandNotConnected(String commandLine) {
		if (commandLine.startsWith("help") || commandLine.startsWith("?")) {
			displayHelpNotConnected();
		} else if (commandLine.equals("list") || commandLine.equals("ls")) {
			displayEnvironments(envs);
		} else if (commandLine.startsWith("exit") || commandLine.startsWith("quit")) {
			exit();
		} else if (commandLine.startsWith("connect")) {
			processCommandConnect(commandLine);
		} else if (!commandLine.isEmpty()) {
			logWarn("Invalid command, not recognized");
			displayHelpNotConnected();
		}
	}
	
	/**
	 * Element for connected commands.
	 *
	 * @param commandLine
	 * 			command 
	 */
	private void dispatchCommandConnected(String commandLine) {
		String[] cmdParts = commandLine.split(" ");
		String cmd = cmdParts[0].trim();
		if (cmd.equals("quit")) {
			currentEnv  = null;
			currentDRAGONRIDER = null;
			
		} else if (cmd.equals("exit") ) {
			exit();
			
		} else if (cmd.equals("help") || cmd.equals("?")) {
			displayHelpConnected();
			
		} else if (cmd.equals("features")) {
			displayFeatures(currentDRAGONRIDER.getRelicVault().readAll());
			
		} else if (cmd.equals("properties")) {
			displayProperties(currentDRAGONRIDER.getPropertiesStore().readAllProperties());
			
		} else if (cmd.equals("conf")) {
			displayConf(currentDRAGONRIDER);
			
		}else if (cmd.equals("list") || cmd.equals("ls")) {
			AnsiTerminal.white("\nFeatures:\n");
			displayFeatures(currentDRAGONRIDER.getRelicVault().readAll());
			
			AnsiTerminal.white("\nProperties:\n");
			displayProperties(currentDRAGONRIDER.getPropertiesStore().readAllProperties());
			
		} else if (cmd.equals("enable")) {
			processCommandEnable(commandLine, true);
			System.out.println("");
			displayFeatures(currentDRAGONRIDER.getRelicVault().readAll());
			
		} else if (cmd.equals("disable")) {
			processCommandEnable(commandLine, false);
			displayFeatures(currentDRAGONRIDER.getRelicVault().readAll());
			
		} else if (cmd.equals("enableGroup")) {
			processCommandEnableGroup(commandLine, true);
			displayFeatures(currentDRAGONRIDER.getRelicVault().readAll());
			
		} else if (cmd.equals("disableGroup")) {
			processCommandEnableGroup(commandLine, false);
			displayFeatures(currentDRAGONRIDER.getRelicVault().readAll());
			
		} else if (cmd.equals("addToGroup")) {
			processCommandAddGroup(commandLine);
			displayFeatures(currentDRAGONRIDER.getRelicVault().readAll());
			
		} else if (cmd.equals("removeFromGroup")) {
			processCommandAddGroup(commandLine);
			displayFeatures(currentDRAGONRIDER.getRelicVault().readAll());
			
		} else if (cmd.equals("grant")) {
			processCommandGrant(commandLine);
			displayFeatures(currentDRAGONRIDER.getRelicVault().readAll());
			
		}  else if (cmd.equals("revoke")) {
			processCommandGrant(commandLine);
			displayFeatures(currentDRAGONRIDER.getRelicVault().readAll());
			
		} else if (cmd.equals("enableAudit")) {
			processCommandEnableEnableAudit(commandLine, true);
			Map <String, DragonRider> mappi = new HashMap<String, DragonRider>();
			mappi.put(currentEnv, currentDRAGONRIDER);
			System.out.println("");
			displayEnvironments(mappi);
			
		}  else if (cmd.equals("disableAudit")) {
			processCommandEnableEnableAudit(commandLine, false);
			Map <String, DragonRider> mappi = new HashMap<String, DragonRider>();
			mappi.put(currentEnv, currentDRAGONRIDER);
			System.out.println("");
			displayEnvironments(mappi);
			
		} else if (cmd.equals("update")) {
			processCommandUpdateProperty(commandLine);
			System.out.println("");
			displayProperties(currentDRAGONRIDER.getPropertiesStore().readAllProperties());
			
		} else {
			logWarn("Invalid command, not recognized");
			DragonRiderHeraldHallDisplay.displayHelpConnected();
		}
	}
	
	private void processCommandUpdateProperty(String commandLine) {
		try {
			CommandLine cmd = CMD_PARSER.parse(propertyOptions(), commandLine.split(" "));
			if (cmd.getArgList().size() != 1 || !cmd.hasOption("p") || !cmd.hasOption("v")) {
				logError("Invalid command, expecting update -p <property> -v <value>");
			} else {
				String property = cmd.getOptionValue('p');
				String value    = cmd.getOptionValue('v');
				if (!currentDRAGONRIDER.getPropertiesStore().existProperty(property)) {
					logWarn("Property " + property + " does not exist, nothing to update");
				} else {
					currentDRAGONRIDER.getPropertiesStore().updateProperty(property, value);
					logInfo("Property " + property + " has been updated with " + value);
				}
			}
		} catch (ParseException e) {
			error(e, "parsing error during update property command");
		} catch (Exception e) {
			error(e, "Cannot update property");
		}
	}
	
	private void processCommandAddGroup(String commandLine) {
		try {
			CommandLine cmd = CMD_PARSER.parse(addGroupOptions(), commandLine.split(" "));
			if (cmd.getArgList().size() != 1 || !cmd.hasOption("f") || !cmd.hasOption("g")) {
				logError("Invalid command, expecting addToGroup[removeFromGroup] -f <featureName> -g <grouName>");
			} else {
				String feature = cmd.getOptionValue('f');
				String group   = cmd.getOptionValue('g');
				if (!currentDRAGONRIDER.getRelicVault().exist(feature)) {
					logWarn("Feature does not exist, nothing updated");
				} else {
					if (cmd.getArgList().get(0).equals("addToGroup")) {
						currentDRAGONRIDER.getRelicVault().addToGroup(feature, group);
						logInfo(FEATURE + feature + " has been added to group " + group);
					} else if (cmd.getArgList().get(0).equals("removeFromGroup")) {
						String currentGroup = currentDRAGONRIDER.getRelicVault().read(feature).getGroup();
						if (group.equals(currentGroup)) {
							currentDRAGONRIDER.getRelicVault().removeFromGroup(feature, group);
							logInfo(FEATURE + feature + " has been removed from group: " + group);
						} else if (currentGroup == null || currentGroup.isEmpty()){
							logWarn("The groupName is invalid expected:" + currentGroup + " but was [" + group + "]");
						} else {
							logWarn("Cannot remove group: there are no group on this feature");
						}
					}
				}
			}
		} catch (ParseException e) {
			error(e, "Error during addToGroup/removeFromGroup command");
		}
	}
	
	private void processCommandGrant(String commandLine) {
		try {
			CommandLine cmd = CMD_PARSER.parse(grantOptions(), commandLine.split(" "));
			if (cmd.getArgList().size() != 1 || !cmd.hasOption("f") || !cmd.hasOption("r")) {
				logError("Invalid command, expecting grant[revoke] -r <role> -f <featureName>");
			} else {
				String feature = cmd.getOptionValue('f');
				String role    = cmd.getOptionValue('r');
				if (!currentDRAGONRIDER.getRelicVault().exist(feature)) {
					logWarn("Feature does not exist, nothing updated");
				} else {
					if (cmd.getArgList().get(0).equals("grant")) {
						currentDRAGONRIDER.getRelicVault().grantRoleOnFeature(feature, role);
						logInfo("Role " + role + " has been added to feature " + feature);
					} else if (cmd.getArgList().get(0).equals("revoke")) {
						Set< String > permissions = currentDRAGONRIDER.getRelicVault().read(feature).getPermissions();
						if (permissions == null) {
							logWarn("The role is invalidn there is no role on the feature " + feature);
						} else if (permissions.contains(role)) {
							currentDRAGONRIDER.getRelicVault().removeRoleFromFeature(feature, role);
							logInfo(FEATURE + feature + " has not more role " + role);
						} else {
							logWarn("The role is invalid expected one of " + permissions.toString());
						}
					}
				}
			}
		} catch (ParseException e) {
			error(e, "Error during addToGroup/removeFromGroup command");
		}
	}
	
	
	/**
	 * Command to connect.
	 *
	 * @param commandLine
	 * 			execute command line
	 */
	private void processCommandConnect(String commandLine) {
		try {
			CommandLine cmd = CMD_PARSER.parse(connectOptions(), commandLine.split(" "));
			if (cmd.getArgList().size() != 2) {
				logError("Invalid command, expecting connect <envName> [-u user] [-p password]");
			} else if (users.isEmpty()) {
				connectEnv(cmd.getArgList().get(1));
			} else if (!cmd.hasOption("u") || !cmd.hasOption("p")) {
				logWarn("Connection is not setup as opened, expecting credentials");
				logError("Invalid syntax expected connect <envName> -u <user> -p <password>");
			} else {
				String user     = cmd.getOptionValue('u');
				String password = cmd.getOptionValue('p');
				if (!users.containsKey(user) || !users.get(user).equals(password)) {
					logError("Invalid credentials, check users");
				} else {
					connectEnv(cmd.getArgList().get(1));
				}
			}
		} catch (ParseException e) {
			error(e, ERROR_DURING_CONNECT_COMMAND);
		}
	}
	
	/**
	 * Process commandline when an environment is already selected.
	 *
	 * @param commandLine
	 * 		current command line
	 * @param enable
	 * 		flag to disable or enable features
	 */
	private void processCommandEnable(String commandLine, boolean enable) {
		try {
			CommandLine cmd = CMD_PARSER.parse(enableFeatureOptions(), commandLine.split(" "));
			if (cmd.getArgList().size() != 1 || !cmd.hasOption("f") ) {
				logWarn("Invalid command, expecting enable/disable -f <featureName>");
			} else {
				String featureName = cmd.getOptionValue('f');
				if (!currentDRAGONRIDER.getRelicVault().exist(featureName)) {
					logWarn("Feature [" + featureName + "] not found");
					
				} else if (enable){
					currentDRAGONRIDER.getRelicVault().enable(featureName);
					logInfo(FEATURE + featureName + " is now enabled") ;
					
				} else {
					currentDRAGONRIDER.getRelicVault().disable(featureName);
					logInfo(FEATURE + featureName + " is now disabled") ;
				}
			}
		} catch (ParseException moe) {
			error(moe, ERROR_DURING_CONNECT_COMMAND);
		}
	}
	
	private void processCommandEnableEnableAudit(String commandLine, boolean enable) {
		try {
			CMD_PARSER.parse(new Options(), commandLine.split(" "));
			currentDRAGONRIDER.setEnableAudit(enable);
			if (enable) {
				logInfo("Audit enabled for environment " + currentEnv);
			} else {
				logInfo("Audit disabled for environment " + currentEnv);
			}
		} catch (ParseException e) {
			error(e, "Error during enableAudit command");
		}
	}
	
	private void processCommandEnableGroup(String commandLine, boolean enable) {
		try {
			CommandLine cmd = CMD_PARSER.parse(enableGroupOptions(), commandLine.split(" "));
			if (cmd.getArgList().size() != 1 || !cmd.hasOption("g") ) {
				logWarn("Invalid command, expecting enableGroup/disableGroup -f <groupName>");
			} else {
				String groupName = cmd.getOptionValue('g');
				if (!currentDRAGONRIDER.getRelicVault().existGroup(groupName)) {
					logWarn("Group [" + groupName + "] not found");
				} else if (enable){
					currentDRAGONRIDER.getRelicVault().enableGroup(groupName);
					logInfo("Group " + groupName + " is now enabled") ;
				} else {
					currentDRAGONRIDER.getRelicVault().disableGroup(groupName);
					logInfo("Group " + groupName + " is now disabled") ;
				}
			}
		} catch (ParseException e) {
			error(e, ERROR_DURING_CONNECT_COMMAND);
		}
	}
	
	/**
	 * Selecting environnement.
	 *
	 * @param envName
	 * 		target environment name
	 */
	private void connectEnv(String envName) {
		currentEnv  = envName;
		currentDRAGONRIDER = envs.get(currentEnv);
		if (currentDRAGONRIDER == null) {
			logWarn("Invalid environment name, please check");
			displayEnvironments(envs);
			currentEnv  = null;
		} else {
			logInfo("Environment [" + currentEnv + "] is now selected");
		}
	}
	
	/**
	 * Parse Spring context.
	 */
	@SuppressWarnings("unchecked")
	public void parseSpringContext(String fileName) {
		try {
			logInfo("Loading configurations from classpath file [" + fileName + "]");
			ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext(fileName);
			this.envs = ctx.getBeansOfType(DragonRider.class);
			if (ctx.containsBean("AUTHORIZED_USERS")) {
				this.users = (Map<String, String>) ctx.getBean("AUTHORIZED_USERS");
			}
			ctx.close();
		} catch (RuntimeException fne) {
			error(fne, "Cannot parse Spring context");
		}
	}
	
	/**
	 * Exit
	 */
	private void exit() {
		logInfo("Exiting DragonRider... Good Bye");
		foreGroundColor(AnsiForegroundColor.WHITE);
		textAttribute(AnsiTextAttribute.CLEAR);
		System.exit(0);
	}
	
	/**
	 * Error.
	 * 
	 * @param t
	 * 		current erorr
	 * @param message
	 */
	private void error(Throwable t, String message) {
		logError(t.getClass().getName() + " : " + t.getMessage() + "[" + message + "]");
	}
	
	/**
	 * @return the currentEnv
	 */
	public String getCurrentEnv() {
		return currentEnv;
	}
	
	/**
	 * @return the currentDRAGONRIDER
	 */
	public DragonRider getCurrentDRAGONRIDER() {
		return currentDRAGONRIDER;
	}	
}

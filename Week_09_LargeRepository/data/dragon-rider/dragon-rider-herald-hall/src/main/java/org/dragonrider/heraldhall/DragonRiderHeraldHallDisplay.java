package org.dragonrider.heraldhall;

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
import static org.dragonrider.heraldhall.ansi.AnsiTerminal.cyan;
import static org.dragonrider.heraldhall.ansi.AnsiTerminal.white;
import static org.dragonrider.heraldhall.ansi.AnsiTerminal.yellow;
import static org.dragonrider.heraldhall.ansi.AnsiTerminal.green;
import static org.dragonrider.heraldhall.ansi.AnsiTerminal.red;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.dragonrider.DragonRider;
import org.dragonrider.heraldhall.ansi.AnsiForegroundColor;
import org.dragonrider.heraldhall.ansi.AnsiTerminal;
import org.dragonrider.heraldhall.ansi.AnsiTextAttribute;
import org.dragonrider.core.Feature;
import org.dragonrider.core.RelicVault;
import org.dragonrider.property.Property;
import org.dragonrider.property.PropertyBigDecimal;
import org.dragonrider.property.PropertyBigInteger;
import org.dragonrider.property.PropertyBoolean;
import org.dragonrider.property.PropertyByte;
import org.dragonrider.property.PropertyDouble;
import org.dragonrider.property.PropertyFloat;
import org.dragonrider.property.PropertyInt;
import org.dragonrider.property.PropertyLogLevel;
import org.dragonrider.property.PropertyLong;
import org.dragonrider.property.PropertyShort;
import org.dragonrider.property.EstateScroll;
import org.dragonrider.property.store.PropertyStore;
import org.dragonrider.utils.Util;

/**
 * Render all component for the DRAGONRIDER commands.
 *
 * @author @clunven
 */
public class DragonRiderHeraldHallDisplay {
	
	/** Mapping from simple 'String' <=> 'org.dragonrider.property.EstateScroll'. */
    private static Map < String , String > uxTypes = new HashMap< String , String>();
    
    /**
     * Initialized Primitive to work with Properties.
     */
    static {
        uxTypes.put(Byte.class.getSimpleName(), PropertyByte.class.getName());
        uxTypes.put(Short.class.getSimpleName(), PropertyShort.class.getName());
        uxTypes.put(Integer.class.getSimpleName(), PropertyInt.class.getName());
        uxTypes.put(Long.class.getSimpleName(), PropertyLong.class.getName());
        uxTypes.put(Double.class.getSimpleName(), PropertyDouble.class.getName());
        uxTypes.put(Boolean.class.getSimpleName(), PropertyBoolean.class.getName());
        uxTypes.put(Float.class.getSimpleName(), PropertyFloat.class.getName());
        uxTypes.put(BigInteger.class.getSimpleName(), PropertyBigInteger.class.getName());
        uxTypes.put(BigDecimal.class.getSimpleName(), PropertyBigDecimal.class.getName());
        uxTypes.put("LogLevel", PropertyLogLevel.class.getName());
        uxTypes.put(String.class.getSimpleName(), EstateScroll.class.getName());
    }
    
	/**
	 * Default constructor.
	 */
	private DragonRiderHeraldHallDisplay() {
	}
		
	/**
	 * Start Banner.
	 */
	public static void displayBanner() {
		AnsiTerminal.foreGroundColor(AnsiForegroundColor.GREEN);
        System.out.println("  __  __ _  _   _ ");
        System.out.println(" / _|/ _| || | (_)");
        System.out.println("| |_| |_| || |_| |");
        System.out.println("|  _|  _|__   _| |");
        System.out.println("|_| |_|    |_|_/ |");
        System.out.print("             |__/   ");
        System.out.println("\n");
	}
	
	/**
	 * Display prompt like "dragonrider@DEV>".
	 *
	 * @param currentEnv
	 * 		environment selected if exists
	 */
	public static void displayPrompt(String currentEnv) {
		System.out.println();
		AnsiTerminal.foreGroundColor(AnsiForegroundColor.GREEN);
		System.out.print("dragonrider");
		if (null != currentEnv) {
			AnsiTerminal.foreGroundColor(AnsiForegroundColor.WHITE);
			System.out.print("@");
			AnsiTerminal.foreGroundColor(AnsiForegroundColor.YELLOW);
			System.out.print(currentEnv);
			AnsiTerminal.foreGroundColor(AnsiForegroundColor.WHITE);
		}
		System.out.print(">");
		System.out.flush();
		AnsiTerminal.foreGroundColor(AnsiForegroundColor.WHITE);
	}
	
	/**
	 * Template for helps.
	 *
	 * @param opt
	 * 		options
	 * @param message
	 * 		current messages
	 */
	private static void lineHelp(String opt, String message) {
		System.out.println("");
		cyan("  " + StringUtils.rightPad(opt, 43));
		white(message);
	}
	
	/**
	 * Help when no environnement is selected.
	 */
	public static void displayHelpNotConnected() {
		System.out.print("\nUsage (you are not connected) :");
		lineHelp("?, help", "Display this help");
		lineHelp("ls,list", "List available environments");
		lineHelp("connect <envName> [-u <user>] [-p <passwd>]", "Connect to target environments");
		lineHelp("exit,quit", "Exit the program\n");
	}

	/**
	 * Help when an environnement is selected.
	 */
	public static void displayHelpConnected() {
		System.out.print("\nUsage (you are connected):");
		lineHelp("?, help", "Display this help");
		lineHelp("conf", "Display dragonrider configuration for this env");
		lineHelp("ls,list", "List all available elements");
		lineHelp("features", "List available features");
		lineHelp("properties", "List available properties");
		lineHelp("enableAudit", "Enable audit capability for current");
		lineHelp("disableAudit", "Disable audit capability for current");
		lineHelp("enable -f <feature>", "Toggle ON feature");
		lineHelp("disable -f <feature>", "Toggle OFF feature");
		lineHelp("grant -r <role> -f <feature>", "Grant role on feature");
		lineHelp("revoke -r <role> -f <feature>", "Revoke role on feature");
		lineHelp("enableGroup -g <group>", "Toggle ON group");
		lineHelp("disableGroup -g <group>", "Toggle OFF group");
		lineHelp("addToGroup -f <feature> -g <group>", "Add feature to target group");
		lineHelp("removeFromGroup -f <feature> -g <group>", "Remove feature to target group");
		lineHelp("update -p <property> -v <value>", "Update Property value");
		lineHelp("quit", "Disconnect from current env");
		lineHelp("exit", "Exit the program");
		System.out.println("");
	}
	
	/**
	 * Display a table of available environments.
	 *
	 * @param envs
	 * 		environnements in config file
	 */
	public static void displayEnvironments(Map < String, DragonRider> envs) {
		yellow("+--------------------+----------+------------+-------+----------+\n");
		System.out.print("|");
		cyan(" Environments       ");
		yellow("|");
		cyan(" Features ");
		yellow("|");
		cyan(" Properties ");
		yellow("|");
		cyan(" Audit ");
		yellow("|");
		cyan(" Security ");
		yellow("|\n");
		System.out.println("+--------------------+----------+------------+-------+----------+");
		for(Map.Entry<String, DragonRider> entries : envs.entrySet()) {
			RelicVault  fs = entries.getValue().getRelicVault();
			PropertyStore ps = entries.getValue().getPropertiesStore();
			yellow("|  ");
			green(StringUtils.rightPad(entries.getKey(), 18));
			yellow("|  ");
			String relicvault = "---";
			if (fs != null) {
				relicvault = String.valueOf(fs.readAll().size());
			}
			white(StringUtils.rightPad(relicvault, 8));
			yellow("|  ");
			String propertyStore = "---";
			if (fs != null) {
				propertyStore = String.valueOf(ps.listPropertyNames().size());
			}
			white(StringUtils.rightPad(propertyStore, 10));
			yellow("|");
			AnsiTerminal.textAttribute(AnsiTextAttribute.BOLD);
			if (entries.getValue().isEnableAudit()) {
				green("  ON   ");
			} else {
				red("  OFF  ");
			}
			AnsiTerminal.textAttribute(AnsiTextAttribute.CLEAR);
			yellow("|");
			AnsiTerminal.textAttribute(AnsiTextAttribute.BOLD);
			if (entries.getValue().getAuthorizationsManager() != null) {
				green("  ON      ");
			} else {
				red("  OFF     ");
			}
			AnsiTerminal.textAttribute(AnsiTextAttribute.CLEAR);
			yellow("|\n");
		}
		System.out.println("+--------------------+----------+------------+-------+----------+");
		System.out.println("");
	}
	
	
	/**
	 * Configuration for a sample environnement.
	 *
	 * @param dragonrider
	 * 		dragonrider dedicated to the environnement.
	 */
	public static void displayConf(DragonRider dragonrider) {
		lineHelp("Version", dragonrider.getVersion());
		lineHelp("Autocreate", String.valueOf(dragonrider.isAutocreate()));
		lineHelp("Audit", String.valueOf(dragonrider.isEnableAudit()));
		
		String authManager = "---";
		if (dragonrider.getAuthorizationsManager() != null) {
			authManager = dragonrider.getAuthorizationsManager().getClass().getName();
		}
		lineHelp("Authorization Manager", authManager);
		
		String featStore = "---";
		if (dragonrider.getRelicVault() != null) {
			featStore = dragonrider.getRelicVault().getClass().getName();
		}
		lineHelp("Feature Store", featStore);
		
		String propStore = "---";
		if (dragonrider.getPropertiesStore() != null) {
			propStore = dragonrider.getPropertiesStore().getClass().getName();
		}
		lineHelp("Property Store", propStore);
		
		String evtStore = "---";
		if (dragonrider.getEventRepository() != null) {
			evtStore = dragonrider.getEventRepository().getClass().getName();
		}
		lineHelp("Event Store", evtStore);
	}
	
	/**
	 * Command line uptime
	 */
	public static void displayProperties(Map < String, Property<?> > properties) {
		if (properties == null || properties.isEmpty()) {
			System.out.println(" There are no properties in the store");
		}
		yellow("+--------------------+--------------------+--------------------+--------------------------------+");
		System.out.print("\n|");
		cyan(" Property names     ");
		yellow("|");
		cyan(" Value              ");
		yellow("|");
		cyan(" Type               ");
		yellow("|");
		cyan(" FixedValues                    ");
		yellow("|");
		System.out.println("\n+--------------------+--------------------+--------------------+--------------------------------+");
		for (Property<?> prop : properties.values()) {
			yellow("| ");
			AnsiTerminal.textAttribute(AnsiTextAttribute.BOLD);
			AnsiTerminal.foreGroundColor(AnsiForegroundColor.GREEN);
			System.out.print(StringUtils.rightPad(prop.getName(), 19));
			AnsiTerminal.textAttribute(AnsiTextAttribute.CLEAR);
			yellow("| ");
			white(StringUtils.rightPad(prop.asString(), 19));
			yellow("| ");
			
			String pType = prop.getType();
			if (uxTypes.containsValue(prop.getType())) {
				pType = Util.getFirstKeyByValue(uxTypes, prop.getType());
	        }
			white(StringUtils.rightPad(pType, 19));
			yellow("| ");
			String fixedValues = "---";
			if (prop.getFixedValues() != null && !prop.getFixedValues().isEmpty()) {
				fixedValues = prop.getFixedValues().toString();
				if (fixedValues.length() > 31) {
					fixedValues = fixedValues.substring(0, 28) + "...";
				}
			}
			white(StringUtils.rightPad(fixedValues, 31));
			yellow("|\n");
		}
		System.out.println("+--------------------+--------------------+--------------------+--------------------------------+");
	}
	
	/**
	 * Command line uptime
	 */
	public static void displayFeatures(Map < String, Feature > features) {
		if (features == null || features.isEmpty()) {
			System.out.println(" There are no features in the store");
		}
		AnsiTerminal.foreGroundColor(AnsiForegroundColor.YELLOW);
		System.out.println("+--------------------+--------+---------------+--------------------------------+");
		System.out.print("|");
		AnsiTerminal.textAttribute(AnsiTextAttribute.BOLD);
		AnsiTerminal.foreGroundColor(AnsiForegroundColor.CYAN);
		System.out.print(" Feature names      ");
		AnsiTerminal.textAttribute(AnsiTextAttribute.CLEAR);
		AnsiTerminal.foreGroundColor(AnsiForegroundColor.YELLOW);
		System.out.print("|");
		AnsiTerminal.textAttribute(AnsiTextAttribute.BOLD);
		AnsiTerminal.foreGroundColor(AnsiForegroundColor.CYAN);
		System.out.print(" State  ");
		AnsiTerminal.textAttribute(AnsiTextAttribute.CLEAR);
		AnsiTerminal.foreGroundColor(AnsiForegroundColor.YELLOW);
		System.out.print("|");
		AnsiTerminal.textAttribute(AnsiTextAttribute.BOLD);
		AnsiTerminal.foreGroundColor(AnsiForegroundColor.CYAN);
		System.out.print(" Group         ");
		AnsiTerminal.textAttribute(AnsiTextAttribute.CLEAR);
		AnsiTerminal.foreGroundColor(AnsiForegroundColor.YELLOW);
		System.out.print("|");
		AnsiTerminal.textAttribute(AnsiTextAttribute.BOLD);
		AnsiTerminal.foreGroundColor(AnsiForegroundColor.CYAN);
		System.out.print(" Roles                          ");
		AnsiTerminal.textAttribute(AnsiTextAttribute.CLEAR);
		AnsiTerminal.foreGroundColor(AnsiForegroundColor.YELLOW);
		System.out.println("|");
		System.out.println("+--------------------+--------+---------------+--------------------------------+");
		for (Feature feat : features.values()) {
			AnsiTerminal.foreGroundColor(AnsiForegroundColor.YELLOW);
			System.out.print("| ");
			AnsiTerminal.textAttribute(AnsiTextAttribute.BOLD);
			AnsiTerminal.foreGroundColor(AnsiForegroundColor.GREEN);
			System.out.print(StringUtils.rightPad(feat.getUid(), 19));
			
			AnsiTerminal.textAttribute(AnsiTextAttribute.CLEAR);
			AnsiTerminal.foreGroundColor(AnsiForegroundColor.YELLOW);
			System.out.print("| ");
			if (feat.isEnable()) {
				AnsiTerminal.textAttribute(AnsiTextAttribute.BOLD);
				AnsiTerminal.foreGroundColor(AnsiForegroundColor.GREEN);
				System.out.print(StringUtils.rightPad("ON", 7));
			} else {
				AnsiTerminal.textAttribute(AnsiTextAttribute.BOLD);
				AnsiTerminal.foreGroundColor(AnsiForegroundColor.RED);
				System.out.print(StringUtils.rightPad("OFF", 7));
			}
			
			AnsiTerminal.textAttribute(AnsiTextAttribute.CLEAR);
			AnsiTerminal.foreGroundColor(AnsiForegroundColor.YELLOW);
			System.out.print("| ");
			AnsiTerminal.textAttribute(AnsiTextAttribute.BOLD);
			AnsiTerminal.foreGroundColor(AnsiForegroundColor.WHITE);
			String groupName = "---";  
			if (!StringUtils.isEmpty(feat.getGroup())) {
				groupName = feat.getGroup();
			}
			System.out.print(StringUtils.rightPad(groupName, 14));
			
			AnsiTerminal.textAttribute(AnsiTextAttribute.CLEAR);
			AnsiTerminal.foreGroundColor(AnsiForegroundColor.YELLOW);
			System.out.print("| ");
			AnsiTerminal.textAttribute(AnsiTextAttribute.BOLD);
			AnsiTerminal.foreGroundColor(AnsiForegroundColor.WHITE);
			String roles = feat.getPermissions().toString();
			roles = roles.substring(1, roles.length()-1);
			if ("".equals(roles)) {
				roles = "---";
			}
			System.out.print(StringUtils.rightPad(roles, 31));
			
			AnsiTerminal.textAttribute(AnsiTextAttribute.CLEAR);
			AnsiTerminal.foreGroundColor(AnsiForegroundColor.YELLOW);
			System.out.println("| ");
		}
		AnsiTerminal.textAttribute(AnsiTextAttribute.CLEAR);
		AnsiTerminal.foreGroundColor(AnsiForegroundColor.YELLOW);
		System.out.println("+--------------------+--------+---------------+--------------------------------+");
	}

}

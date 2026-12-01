package org.dragonrider.utils;

/*
 * #%L
 * dragonrider-core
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

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

import org.dragonrider.DragonRider;
import org.dragonrider.core.Feature;
import org.dragonrider.property.Property;

/**
 * Generation of Java Interface.
 *
 * @author Cedrick LUNVEN (@clunven)
 */
public class GeneratorUtils {

    /** XML Generation constants. */
    private static final String ENCODING = "UTF-8";
    
    /**
     * Hide constructor.
     */
    private GeneratorUtils() {
    }
    
    /**
     * Generate target Java Interface.
     *
     * @param dragonrider
     *      current dragonrider bean
     * @return 
     *      data as inputstream
     * @throws IOException
     *             error occu
     */
    public static String generateInterfaceConstantsSource(DragonRider dragonrider) {
        Util.assertNotNull(dragonrider);
        StringBuilder sb = new StringBuilder();
        sb.append("/**\r\n * Constants for dragonrider features and properties.");
        sb.append("\r\n * Generated on : " + new SimpleDateFormat("yyyy-MM-DD HH:mm").format(new Date()));
        sb.append("\r\n *");
        sb.append("\r\n * @author DRAGONRIDER Generator Engine");
        sb.append("\r\n */");
        sb.append("\r\npublic interface DragonRiderConstants {");
        sb.append("\r\n");
        sb.append("\r\n   // -------------------------");
        sb.append("\r\n   //  Features ");
        sb.append("\r\n   // -------------------------");
        sb.append("\r\n");
        for (Map.Entry<String, Feature> feat : dragonrider.getRelicVault().readAll().entrySet()) {
            sb.append("\r\n   /* Feature '" + feat.getKey() + "' : '" + feat.getValue().getDescription() + "' */");
            sb.append("\r\n   String FEATURE_" + feat.getKey().replaceAll(" ", "_").toUpperCase() + " = \"" + feat.getKey()
                    + "\";");
            sb.append("\r\n");
        }
        sb.append("\r\n   // -------------------------");
        sb.append("\r\n   //  Groups ");
        sb.append("\r\n   // -------------------------");
        sb.append("\r\n");
        for (String groupName : dragonrider.getRelicVault().readAllGroups()) {
            sb.append("\r\n   /* Group '" + groupName + "' */");
            sb.append(
                    "\r\n   String FEATURE_GROUP_" + groupName.replaceAll(" ", "_").toUpperCase() + " = \"" + groupName + "\";");
            sb.append("\r\n");
        }
        sb.append("\r\n   // -------------------------");
        sb.append("\r\n   //  Properties ");
        sb.append("\r\n   // -------------------------");
        sb.append("\r\n");
        for (Map.Entry<String, Property<?>> prop : dragonrider.getPropertiesStore().readAllProperties().entrySet()) {
            sb.append("\r\n   /* Property '" + prop.getKey() + "' : '" + prop.getValue().getDescription() + "' */");
            sb.append("\r\n   String PROPERTY_" + prop.getKey().replaceAll(" ", "_").toUpperCase() + " = \"" + prop.getKey()
                    + "\";");
            sb.append("\r\n");
        }
        sb.append("\r\n}");
        return sb.toString();      
    }
    
    public static InputStream exportInterfaceConstants(DragonRider dragonrider)  throws IOException {   
       return new ByteArrayInputStream(generateInterfaceConstantsSource(dragonrider).getBytes(ENCODING));
    }
    
    public static void generateInterfaceConstantFile(DragonRider dragonrider, File folder) throws IOException {
        Util.assertNotNull(folder);
        File outFile = new File(folder.getAbsolutePath() + File.separator + "DragonRiderConstants.java");
        FileWriter out = new FileWriter(outFile);
        out.write(generateInterfaceConstantsSource(dragonrider));
        out.close();
    }

}

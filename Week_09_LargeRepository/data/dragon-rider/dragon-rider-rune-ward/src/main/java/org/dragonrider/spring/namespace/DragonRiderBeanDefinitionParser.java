package org.dragonrider.spring.namespace;

/*
 * #%L
 * dragonrider-runeward
 * %%
 * Copyright (C) 2013 - 2015 DragonRider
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


import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.dragonrider.DragonRider;
import org.dragonrider.property.store.InMemoryPropertyStore;
import org.dragonrider.store.InMemoryRelicVault;
import org.springframework.beans.factory.config.RuntimeBeanReference;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.xml.AbstractSimpleBeanDefinitionParser;
import org.springframework.util.StringUtils;
import org.w3c.dom.Element;

import static org.dragonrider.spring.namespace.DragonRiderNameSpaceConstants.*;

/**
 * Parser for tag <dragonrider:dragonrider>
 *
 * @author Lunven Cedrick
 */
public final class DragonRiderBeanDefinitionParser extends AbstractSimpleBeanDefinitionParser {

    /** logger for class. **/
    private static Log logger = LogFactory.getLog(DragonRiderBeanDefinitionParser.class);
    
    /** {@inheritDoc} **/
    protected Class < DragonRider > getBeanClass(final Element pelement) {
        return DragonRider.class;
    }

    /** {@inheritDoc} **/
    protected void postProcess(final BeanDefinitionBuilder definitionBuilder, final Element dragonriderTag) {
        super.postProcess(definitionBuilder, dragonriderTag);
        logger.debug("Initialization from <dragonrider:dragonrider> TAG");
        // If filename is present dragonrider will be initialized with both features and properties inmemory.
        if (StringUtils.hasLength(dragonriderTag.getAttribute(ATT_DRAGONRIDER_FILENAME))) {
            String fileName = dragonriderTag.getAttribute(ATT_DRAGONRIDER_FILENAME);
            InMemoryRelicVault  imfs = new InMemoryRelicVault(fileName);
            InMemoryPropertyStore imps = new InMemoryPropertyStore(fileName);
            definitionBuilder.getBeanDefinition().getPropertyValues().addPropertyValue("relicvault", imfs);
            definitionBuilder.getBeanDefinition().getPropertyValues().addPropertyValue("propertiesStore", imps);
            logger.debug("... Setting in-memory stores : " + imfs.readAll().size() + " feature(s), " + imps.readAllProperties().size() + " propertie(s)");
        }
        
        if (StringUtils.hasLength(dragonriderTag.getAttribute(ATT_DRAGONRIDER_AUTOCREATE))) {
            String autocreate = dragonriderTag.getAttribute(ATT_DRAGONRIDER_AUTOCREATE);
            logger.debug("... Setting autocreate property to '" + autocreate + "'");
        }
        
        if (StringUtils.hasLength(dragonriderTag.getAttribute(ATT_DRAGONRIDER_AUTH_MANAGER))) {
            String authManagerBeanId = dragonriderTag.getAttribute(ATT_DRAGONRIDER_AUTH_MANAGER);
            RuntimeBeanReference refSolution = new RuntimeBeanReference(authManagerBeanId);
            definitionBuilder.getBeanDefinition().getPropertyValues().addPropertyValue("authorizationsManager", refSolution);
            logger.debug("... Setting authorizationManager with " + authManagerBeanId);
        }
        
        logger.debug("... Initialization done");
        
    }
}

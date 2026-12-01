package org.dragonrider.web.thymeleaf;

/*
 * #%L
 * dragonrider-sample-web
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

import org.dragonrider.DragonRider;
import org.thymeleaf.context.ITemplateContext;
import org.thymeleaf.engine.AttributeName;
import org.thymeleaf.model.IProcessableElementTag;
import org.thymeleaf.standard.processor.AbstractStandardConditionalVisibilityTagProcessor;
import org.thymeleaf.templatemode.TemplateMode;

/**
 * Created by benoitmeriaux on 08/01/15.
 */
public class DragonRiderEnableAttrProcessor extends AbstractStandardConditionalVisibilityTagProcessor {

    protected DragonRiderEnableAttrProcessor(TemplateMode templateMode, String dialectPrefix, String attrName, int precedence) {
        super(templateMode, dialectPrefix, attrName, precedence);
    }

    @Override
    protected boolean isVisible(ITemplateContext iTemplateContext, IProcessableElementTag
            iProcessableElementTag, AttributeName attributeName, String s) {
        final String feature = iProcessableElementTag.getAttributeValue(attributeName);
        if (feature == null || feature.trim().equals("")) {
            return false;
        }
        DragonRider dragonrider = new DragonRider();//getDragonRider(arguments.getContext());
        return dragonrider.check(feature);
    }
}

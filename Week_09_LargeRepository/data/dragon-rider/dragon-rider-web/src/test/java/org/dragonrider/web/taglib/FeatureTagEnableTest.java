package org.dragonrider.web.taglib;

/*
 * #%L
 * dragonrider-web
 * %%
 * Copyright (C) 2013 - 2019 DRAGONRIDER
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
import org.dragonrider.core.ToggleContext;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockPageContext;

import javax.servlet.jsp.tagext.Tag;

import static org.dragonrider.web.embedded.ConsoleConstants.DRAGONRIDER_SESSIONATTRIBUTE_NAME;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.spy;

public class FeatureTagEnableTest {

    private DragonRider dragonrider;
    private FeatureTagEnable featureTagEnable;

    @Before
    public void setUp() {
        dragonrider = spy(new DragonRider());
        dragonrider.createFeature("my-awesome-feature");
        dragonrider.enable("my-awesome-feature");

        MockPageContext pageContext = new MockPageContext();
        pageContext.setAttribute(DRAGONRIDER_SESSIONATTRIBUTE_NAME, dragonrider);
        ((MockHttpServletRequest) pageContext.getRequest()).setLocalName("localhost");

        featureTagEnable = new FeatureTagEnable();
        featureTagEnable.setPageContext(pageContext);
        featureTagEnable.setFeatureid("my-awesome-feature");
        featureTagEnable.setShareHttpSession(false);
    }

    @Test
    public void it_should_render_feature_using_current_execution_context() throws Exception {
        ToggleContext executionContext = dragonrider.getCurrentContext();

        int result = featureTagEnable.doStartTag();

        Assert.assertEquals(Tag.EVAL_BODY_INCLUDE, result);
        Assert.assertSame(executionContext, dragonrider.getCurrentContext());
        Mockito.verify(dragonrider).check("my-awesome-feature", executionContext);
    }

    @Test
    public void it_should_render_feature_using_new_execution_context_because_of_http_session_sharing() throws Exception {
        ToggleContext executionContext = dragonrider.getCurrentContext();

        featureTagEnable.setShareHttpSession(true);
        int result = featureTagEnable.doStartTag();

        Assert.assertEquals(Tag.EVAL_BODY_INCLUDE, result);
        Assert.assertSame(executionContext, dragonrider.getCurrentContext());
        Mockito.verify(dragonrider, never()).check("my-awesome-feature", executionContext);

        ArgumentCaptor<ToggleContext> argContext = ArgumentCaptor.forClass(ToggleContext.class);
        Mockito.verify(dragonrider).check(Mockito.eq("my-awesome-feature"), argContext.capture());

        ToggleContext localExecutionContext = argContext.getValue();
        Assert.assertFalse(localExecutionContext.isEmpty());
        Assert.assertEquals("localhost", localExecutionContext.getString("LOCALE"));
    }
}

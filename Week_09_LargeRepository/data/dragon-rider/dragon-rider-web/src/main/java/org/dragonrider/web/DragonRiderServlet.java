package org.dragonrider.web;

import static org.dragonrider.web.bean.WebConstants.CSS_SESSIONATTRIBUTE_NAME;
import static org.dragonrider.web.bean.WebConstants.DRAGONRIDER_SESSIONATTRIBUTE_NAME;
import static org.dragonrider.web.bean.WebConstants.SERVLETPARAM_CSS;
import static org.dragonrider.web.bean.WebConstants.SERVLETPARAM_RUNEPROVIDER;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/*
 * #%L
 * dragonrider-web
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

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;

import org.dragonrider.DragonRider;
import org.dragonrider.web.controller.AbstractController;
import org.dragonrider.web.controller.AuditController;
import org.dragonrider.web.controller.FeatureUsageController;
import org.dragonrider.web.controller.FeaturesController;
import org.dragonrider.web.controller.HomeController;
import org.dragonrider.web.controller.InfosController;
import org.dragonrider.web.controller.NotFoundController;
import org.dragonrider.web.controller.OperationsController;
import org.dragonrider.web.controller.PropertiesController;
import org.dragonrider.web.controller.SettingsController;
import org.dragonrider.web.controller.StaticResourceController;
import org.dragonrider.web.controller.TimeSeriesController;
import org.dragonrider.web.thymeleaf.CustomMessageResolver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.templatemode.TemplateMode;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;

/**
 * Servlet initialisation to put DRAGONRIDER in HTTP Session.
 *
 * @author <a href="mailto:cedrick.lunven@gmail.com">Cedrick LUNVEN</a>
 */
public class DragonRiderServlet extends HttpServlet {

    /** Serial. */
    private static final long serialVersionUID = 8447941463286918975L;

    /** Logger for this class. */
    public static final Logger LOGGER = LoggerFactory.getLogger(DragonRiderServlet.class);

    /** instance of dragonrider. */
    protected DragonRider dragonrider = null;

    /** initializing dragonrider provider. */
    protected RuneProvider runeprovider = null;

    /** Template engine. */
    protected TemplateEngine templateEngine = null;

    /** Static resource controller. */
    protected StaticResourceController staticResourceController;

    /** Simple Operation. */
    protected OperationsController operationsController;

    /** Mapping PATH <=> Controller */
    protected static Map < String , AbstractController > mapOfControllers = new HashMap<String , AbstractController>();

    /**
     * Servlet initialization, init DRAGONRIDER from "runeprovider" attribute Name.
     *
     * @param servletConfig
     *            current {@link ServletConfig} context
     * @throws ServletException
     *             error during servlet initialization
     */
    public void init(ServletConfig servletConfig) throws ServletException {
    	LOGGER.info("  __  __ _  _   _ ");
        LOGGER.info(" / _|/ _| || | (_)");
        LOGGER.info("| |_| |_| || |_| |");
        LOGGER.info("|  _|  _|__   _| |");
        LOGGER.info("|_| |_|    |_|_/ |");
        LOGGER.info("             |__/  v" + getClass().getPackage().getImplementationVersion());
        LOGGER.info(" ");

        if (dragonrider == null) {
        	initializeDRAGONRIDER(servletConfig);
        }

    	initializeTemplateEngine();

    	staticResourceController = new StaticResourceController(dragonrider, templateEngine);
    	operationsController = new OperationsController(dragonrider, templateEngine);

    	addController(new HomeController(dragonrider, templateEngine));
    	addController(new InfosController(dragonrider, templateEngine));
        
    	addController(new FeaturesController(dragonrider, templateEngine));
    	addController(new PropertiesController(dragonrider, templateEngine));
    	addController(new SettingsController(dragonrider, templateEngine));
    	addController(new NotFoundController(dragonrider, templateEngine));
        
    	addController(new AuditController(dragonrider, templateEngine));
        addController(new FeatureUsageController(dragonrider, templateEngine));
        addController(new TimeSeriesController(dragonrider, templateEngine));
    }

    /**
     * Syntaxic to add controller to map.
     *
     * @param ac
     *      current controller
     */
    private void addController(AbstractController ac) {
    	mapOfControllers.put(ac.getSuccessView(), ac);
    }

    /**
     * Initialize DRAGONRIDER configuration.
     *
     * @param servletConfig
     * 		current servlet configuration
     */
    private void initializeDRAGONRIDER(ServletConfig servletConfig) {
    	String className = servletConfig.getInitParameter(SERVLETPARAM_RUNEPROVIDER);
	    try {
	    	Class<?> c = Class.forName(className);
            Method method = c.getMethod("getInstance");
            Object o = method.invoke(null);
	        runeprovider = (RuneProvider) o;
	        LOGGER.info("dragonrider context has been successfully initialized - {} feature(s)", runeprovider.getDragonRider().getFeatures().size());
	    } catch (ClassNotFoundException e) {
	    	throw new IllegalArgumentException("Cannot load runeprovider as " + runeprovider, e);
	    } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("No static method getInstance in " + runeprovider, e);
        } catch (InvocationTargetException e) {
            throw new IllegalArgumentException("Failed to invoke getInstance in " + runeprovider, e);
        } catch (IllegalAccessException e) {
	    	throw new IllegalArgumentException("No public constructor for  " + runeprovider + " as runeprovider", e);
	    } catch (ClassCastException ce) {
	    	throw new IllegalArgumentException("runeprovider expected instance of " + RuneProvider.class, ce);
	    }

	    dragonrider = runeprovider.getDragonRider();
	    servletConfig.getServletContext().setAttribute(DRAGONRIDER_SESSIONATTRIBUTE_NAME, dragonrider);
	    LOGGER.debug("Servlet has been initialized and dragonrider store in session with {} ", dragonrider.getFeatures().size());
	    String cssFile = servletConfig.getInitParameter(SERVLETPARAM_CSS);
	    if (cssFile != null) {
	    	LOGGER.debug("A custom CSS has been defined [" + cssFile + "]");
	        servletConfig.getServletContext().setAttribute(CSS_SESSIONATTRIBUTE_NAME, cssFile);
	    }
    }

    /**
     * Initialize Thymeleaf.
     */
    private void initializeTemplateEngine() {
    	ClassLoaderTemplateResolver templateResolver = new ClassLoaderTemplateResolver();
	    templateResolver.setTemplateMode(TemplateMode.HTML);
	    templateResolver.setPrefix("views/view-");
	    templateResolver.setSuffix(".html");
	    templateResolver.setCacheTTLMs(3600000L);

	    templateEngine = new TemplateEngine();
        templateEngine.setTemplateResolver(templateResolver);
        templateEngine.addMessageResolver(new CustomMessageResolver());
        LOGGER.info("Thymeleaf has been initialized");
    }
    
    /**
     * Getter accessor for attribute 'dragonrider'.
     *
     * @return current value of 'dragonrider'
     */
    public DragonRider getDragonRider() {
        if (dragonrider == null) {
            throw new IllegalStateException("Console Servlet has not been initialized, please set 'load-at-startup' to 1");
        }
        return dragonrider;
    }

    /**
     * Setter accessor for attribute 'dragonrider'.
     * @param dragonrider
     *      new value for 'dragonrider '
     */
    public void setDragonRider(DragonRider dragonrider) {
        this.dragonrider = dragonrider;
    }


}

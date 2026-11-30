package com.zara.e2e.runners.roles;

import io.cucumber.junit.platform.engine.Constants;
import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

/**
 * Roles module runner. Includes authentication steps for the login Background.
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features/roles")
@ConfigurationParameter(
        key = Constants.GLUE_PROPERTY_NAME,
        value = "com.zara.e2e.stepdefinitions.roles,com.zara.e2e.stepdefinitions.authentication,com.zara.e2e.stepdefinitions"
)
@ConfigurationParameter(
        key = Constants.PLUGIN_PROPERTY_NAME,
        value = "pretty, summary, io.cucumber.core.plugin.SerenityReporterParallel"
)
public class RolesRunner {
}

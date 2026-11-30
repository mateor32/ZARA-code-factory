package com.zara.e2e.runners.authentication;

import io.cucumber.junit.platform.engine.Constants;
import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

/**
 * Authentication module runner. Runs features/authentication/*.feature with the authentication steps + global hooks.
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features/authentication")
@ConfigurationParameter(
        key = Constants.GLUE_PROPERTY_NAME,
        value = "com.zara.e2e.stepdefinitions.authentication,com.zara.e2e.stepdefinitions"
)
@ConfigurationParameter(
        key = Constants.PLUGIN_PROPERTY_NAME,
        value = "pretty, summary, io.cucumber.core.plugin.SerenityReporterParallel"
)
public class AuthenticationRunner {
}

package com.zara.e2e.runners.registro;

import io.cucumber.junit.platform.engine.Constants;
import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

/**
 * Runner del módulo de Registro.
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features/registro")
@ConfigurationParameter(
        key = Constants.GLUE_PROPERTY_NAME,
        value = "com.zara.e2e.stepdefinitions.registro,com.zara.e2e.stepdefinitions"
)
@ConfigurationParameter(
        key = Constants.PLUGIN_PROPERTY_NAME,
        value = "pretty, summary, io.cucumber.core.plugin.SerenityReporterParallel"
)
@ConfigurationParameter(
        key = Constants.FILTER_TAGS_PROPERTY_NAME,
        value = "not @ignorar"
)
public class RegistroRunner {
}

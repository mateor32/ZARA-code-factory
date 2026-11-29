package com.zara.e2e.runners.autenticacion;

import io.cucumber.junit.platform.engine.Constants;
import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

/**
 * Runner del módulo de Autenticación.
 * Ejecuta los escenarios en features/autenticacion/*.feature con los steps
 * definidos en com.zara.e2e.stepdefinitions.autenticacion + hooks globales.
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features/autenticacion")
@ConfigurationParameter(
        key = Constants.GLUE_PROPERTY_NAME,
        value = "com.zara.e2e.stepdefinitions.autenticacion,com.zara.e2e.stepdefinitions"
)
@ConfigurationParameter(
        key = Constants.PLUGIN_PROPERTY_NAME,
        value = "pretty, summary, io.cucumber.core.plugin.SerenityReporterParallel"
)
@ConfigurationParameter(
        key = Constants.FILTER_TAGS_PROPERTY_NAME,
        value = "not @ignorar"
)
public class AutenticacionRunner {
}

package org.testRunner1;

import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(features="src\\test\\resources\\Features\\4_Background.feature", glue="org.stepDefinition1", dryRun=false)
public class TestRunnerBackground {
}

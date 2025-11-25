package org.testRunner1;

import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(features="src\\test\\resources", glue="org.stepDefinition1", dryRun=false,tags="@groupAPPLE")
public class TestRunnerCucumberTableAndGroup {
    //simply give the Feature folder name so, this testRun Run the 3 feature files.
//And Grouping @Tag also tested from here. 
}

package org.testRunner1;

import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(features="C:\\Users\\mages\\Desktop\\Cucumber_Repo\\src\\test\\resources\\Features\\2_ScenarioOutline.feature",
		glue="org.stepDefinition1",dryRun=false )
public class TestRunnerScenarioOutline { }

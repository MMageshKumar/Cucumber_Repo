package org.testRunner1;

import cucumber.api.junit.Cucumber;
import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features="C:\\Users\\mages\\Desktop\\Cucumber_Repo\\src\\test\\resources\\Features\\1_LoginIWithParameters.feature",
		glue="org.stepDefinition1",dryRun=false )

public class TestRunnerLoginIWithParameters {   }



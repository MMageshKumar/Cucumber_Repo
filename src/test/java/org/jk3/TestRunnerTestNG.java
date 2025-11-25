package org.jk3;

import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;
import cucumber.api.testng.AbstractTestNGCucumberTests;

//@RunWith(Cucumber.class)
@CucumberOptions(features="src//test//resources", glue="org.fl3",
                     tags= {"@TestNG"}, dryRun=true)
public class TestRunnerTestNG extends AbstractTestNGCucumberTests{

}

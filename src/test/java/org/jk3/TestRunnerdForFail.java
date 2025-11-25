package org.jk3;

import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(features="src\\test\\resources\\Reports\\Re-Run\\fails.txt", glue="org.fl3")
public class TestRunnerdForFail {
}

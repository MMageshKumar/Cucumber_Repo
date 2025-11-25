package org.testRunner1;

import org.fl3.Customized_JVM_ReportOfFacebook;
import org.junit.AfterClass;
import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;

@RunWith (Cucumber.class)
@CucumberOptions(features="src\\test\\resources\\Features",glue="org.fl3",tags= {"@bala"}, dryRun=false, monochrome=true, 
                     plugin={"pretty",
                    		 "html:src\\test\\resources\\Reports\\htmlreport",
                    		 "json:src\\test\\resources\\Reports\\Json\\tron.json",
                    		 "junit:src\\test\\resources\\Reports\\Junit\\tronq.xml",
                    		 "rerun:src\\test\\resources\\Reports\\Re-Run\\fails.txt"})
public class TestRunnerReporting
{
 // @after class and @Before class only allowed here ---> Royal rule of Junit
	
	@AfterClass
	public static void reportingExecution ()
	{
		Customized_JVM_ReportOfFacebook.jvmRipGenMethod("    ","src\\test\\resources\\Reports\\"
				+ "Json\\tron.json");
		
		System.out.println("Mission Complete");
	}
	
}

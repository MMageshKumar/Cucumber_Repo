package mag.practice;

import org.fl3.Customized_JVM_ReportOfFacebook;
import org.junit.AfterClass;
import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(features=("src//test//resources//Features"),
glue=("mag.practice"),dryRun=false, tags="@KWI",
monochrome=true,plugin= {"pretty","json:src\\test\\resources\\Reports\\Json\\tron.json"})

public class TestRunnerPractice {
	@AfterClass
	public static void reportation ()
	{
		Customized_JVM_ReportOfFacebook.jvmRipGenMethod("","src\\test\\resources\\Reports\\Json\\tron.json");
		
		System.out.println("Mission Complete");
	}

}

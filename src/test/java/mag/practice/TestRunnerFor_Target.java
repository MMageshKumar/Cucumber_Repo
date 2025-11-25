package mag.practice;

import org.fl3.Customized_JVM_ReportOfFacebook;
import org.junit.AfterClass;
import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(features="src//test//resources//Features", glue="mag.practice", tags="@US-Shopping"
,dryRun=false, monochrome=true, plugin= {"pretty","json:C:\\Users\\LENOVO\\eclipse-workspace\\Cuckoo"
		+ "\\src\\test\\resources\\Reports\\TigerKUmar\\mani.json"} )
public class TestRunnerFor_Target {

@AfterClass
   public static void reporting () {
	
	Customized_JVM_ReportOfFacebook.jvmRipGenMethod("C:\\Users\\LENOVO\\eclipse-workspace\\Cuckoo\\"
			+ "src\\test\\resources\\Reports\\New JVM report 19.3.22","C:\\Users\\LENOVO\\eclipse-workspace\\C"
			+ "uckoo\\src\\test\\resources\\Reports\\TigerKUmar\\mani.json");
}
}

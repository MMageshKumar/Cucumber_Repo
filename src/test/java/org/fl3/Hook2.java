package org.fl3;


import java.lang.reflect.Type;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import cucumber.api.Scenario;
import cucumber.api.java.After;
import cucumber.api.java.Before;
import local.resource.BaseClass;

public class Hook2 extends BaseClass {
	
	 @Before
	 public void  ScrShot ()
	 {
		 System.out.println("Before from HOOK");
	 }
	 
	 @After
	 public void ScrShott (Scenario sc)
	 {
		 System.out.println("After from HOOK"); 
		 
		 TakesScreenshot one=(TakesScreenshot) driver;
		 
		 byte[] bs = one.getScreenshotAs(OutputType.BYTES);
		 
		 sc.embed(bs,"image/png");
		 
		 //sc.isFailed(); for taking failed test scenario
		 
		
		 
	 }

}

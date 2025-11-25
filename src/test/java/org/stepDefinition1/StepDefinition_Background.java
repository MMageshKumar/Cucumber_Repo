package org.stepDefinition1;

import org.openqa.selenium.By;

import cucumber.api.java.en.*;
import local.resource.BaseClass;
import local.resource.POMHelp;

public class StepDefinition_Background extends BaseClass {
	
	public POMHelp jk;
	
	@Given("user should in the site of facebook login for background")
	public void user_should_in_the_site_of_facebook_login_for_background() {
	    browserLaunch();
	    urlLaunch("https://www.facebook.com/login/");
	    impTime(10);
	    screenMax();
	}

	@When("insert the valid username {string} and password {string} at corresponding area background")
	public void insert_the_valid_username_and_password_at_corresponding_area_background (String string, String string2) {
	   jk=new POMHelp ();
	   
	  sendKeys(jk.getUsername(),string);
	  sendKeys(jk.getPassword(), string2);
	}

	@Then("click the {string} button background")
	public void click_the_button_background(String string) throws InterruptedException {
		if (string.equals("login")) {
			clickWeb(jk.getLogin());
			  Thread.sleep(50000);
			  
		} else if(string.equals("ForgotAccount")) {
			clickWeb(driver.findElement(By.xpath("//a[text()='Forgotten account?']")));
			Thread.sleep(50000);
		}
	  
	  
	  browserClose();
	}
	
	
	
	//-------------------For second Scenario (but first scenario support)------------------------//
	
	@When("insert the valid username {string} and password {string} at corresponding area two")
	public void insert_the_valid_username_and_password_at_corresponding_area_two(String string, String string2) {
		 jk=new POMHelp ();
		   
		  sendKeys(jk.getUsername(),string);
		  sendKeys(jk.getPassword(), string2);
	}



}

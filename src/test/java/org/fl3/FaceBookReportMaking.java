package org.fl3;

import static org.junit.Assert.assertTrue;
import cucumber.api.java.en.*;
import local.resource.BaseClass;
import local.resource.POMHelp;

public class FaceBookReportMaking extends BaseClass
{
	 public static POMHelp pom;

	@Given("with good internet connection browser and url launched page one")
	public void with_good_internet_connection_browser_and_url_launched_page_one() {
		
		browserLaunch();
		impTime(10);
		screenMax();
	    urlLaunch("https://www.facebook.com/");
	}

	@When("give the username {string} and password {string} corresponding area wise one")
	public void give_the_username_and_password_corresponding_area_wise_one(String string, String string2) {
	   pom=new POMHelp ();
	   
	   sendKeys(pom.getUsername(), string);
	   sendKeys(pom.getPassword(), string2);
	}

	@Then("press the login button and wait a second see the negative result one")
	public void press_the_login_button_and_wait_a_second_see_the_negative_result_one() throws InterruptedException {
	    
		clickWeb(pom.getLogin());
		Thread.sleep(5000);
		
		//browserClose();
	}

	@When("press the create account link one")
	public void press_the_create_account_link_one() {
	
		clickWeb(x("//a[@class='_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy']"));
	}

	@When("give all registeration values with one invalid one")
	public void give_all_registeration_values_with_one_invalid_one() {
		
		sendKeys(x("//*[@name='firstname']"),"srinivasan");
		sendKeys(x("//*[@name='lastname']"), "ramamoorthy");
		sendKeys(x("//*[text()='Mobile number or email address']//following-sibling::input"), "ramapolice@gmail.com");
		sendKeys(x("//*[@autocomplete='new-password']"), "ramamoorthy");
		
		mouseaction().moveToElement(x("//*[text()='Male']")).click().perform();
		
		//WebElement one = x("//*[@name='birthday_day']");
		//Select sel=new Select (one);
		clickWeb(x("//*[@value='21']"));
		//sel.selectByVisibleText("21");
		
		clickWeb(x("//*[text()='Feb']"));
		
		clickWeb(x("//*[@value='2000']"));
	   
	}

	@Then("press the ok button see the negative result one")
	public void press_the_ok_button_see_the_negative_result_one() throws InterruptedException {
		
		clickWeb(x("(//button[@type='submit'])[2]"));
		
		Thread.sleep(5000);
		
		//browserClose();
	    
	}

	@Given("with good internet connectioned browser and url launched page two")
	public void with_good_internet_connectioned_browser_and_url_launched_page_two() {
		browserLaunch();
		impTime(10);
		screenMax();
	    urlLaunch("https://www.facebook.com/");
	}

	@When("give the username {string} and password {string} corresponding areawise two")
	public void give_the_username_and_password_corresponding_areawise_two(String string, String string2) throws InterruptedException {
		pom=new POMHelp ();
		
		sendKeys(pom.getUsername(), string);
		sendKeys(pom.getPassword(), string2);
	}

	@Then("press the login button and wait a second see the regative result two")
	public void press_the_login_button_and_wait_a_second_see_the_regative_result_two() throws InterruptedException {
		
		clickWeb(pom.getLogin());
		Thread.sleep(5000);
		
		//browserClose();
	}

	@When("press the create account link two")
	public void press_the_create_account_link_two() {
	   assertTrue(false);
	}

	@When("give all registeration values with one invalid two")
	public void give_all_registeration_values_with_one_invalid_two() {
	    
	}

	@Then("press the ok button see the negative result two")
	public void press_the_ok_button_see_the_negative_result_two() {
	   
	}
}

package org.stepDefinition1;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import cucumber.api.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;

public class StepDefinition_CucumberTableAndGroup {
	
	public static WebDriver driver;
	
	@Given("user should in the site of facebook login 3")
	public void user_should_in_the_site_of_facebook_login_3() {
		WebDriverManager.chromedriver().setup();
		driver =new ChromeDriver (); 
		
		driver.get("https://www.facebook.com/login/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	@When("user should insert the username and password 3")
	public void user_should_insert_the_username_and_password_3(io.cucumber.datatable.DataTable bag) {
		
		List<Map<String, String>> wahid = bag.asMaps();
		
	driver.findElement(By.xpath("//input[@name='email']")).sendKeys(wahid.get(2).get("user"));
   // driver.findElement(By.xpath("//input[@name='pass']")).sendKeys(one1);
	}

	@Then("user after click the click 3")
	public void user_after_click_the_click_3() {
		//driver.findElement(By.xpath("//button[@value='1']")).click();
	}

}

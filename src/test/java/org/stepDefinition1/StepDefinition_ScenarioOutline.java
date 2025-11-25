package org.stepDefinition1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import cucumber.api.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;

public class StepDefinition_ScenarioOutline {
	
	public WebDriver driver;
	
	@Given("user should in the site of facebook login")
	public void user_should_in_the_site_of_facebook_login() {
		WebDriverManager.chromedriver().setup();
		driver =new ChromeDriver (); 
		
		driver.get("https://www.facebook.com/login/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	@When("user should insert the {string} and {string}")
	public void user_should_insert_the_and(String string, String string2) {
		
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys(string);
		driver.findElement(By.xpath("//input[@name='pass']")).sendKeys(string2);
		
	}

	@Then("user after click the li")
	public void user_after_click_the_li() {
		driver.findElement(By.xpath("//button[@value='1']")).click();
		
	}

}

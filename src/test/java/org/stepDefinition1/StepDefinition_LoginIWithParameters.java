package org.stepDefinition1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import cucumber.api.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;

public class StepDefinition_LoginIWithParameters {

	public WebDriver driver;
	
	@Given("facebook url to launch from chrome browser")
	public void facebook_url_to_launch_from_chrome_browser() {
		
		WebDriverManager.chromedriver().setup();
		driver =new ChromeDriver (); 
		
		driver.get("https://www.facebook.com/login/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	@When("insert the valid username {string} and password {string} at corresponding area")
	public void insert_the_valid_username_and_password_at_corresponding_area(String string, String string2) {
		
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys(string);
		driver.findElement(By.xpath("//input[@name='pass']")).sendKeys(string2);
	    
		
	}

	@Then("click the login button")
	public void click_the_login_button() {
		driver.findElement(By.xpath("//button[@value='1']")).click();
	    
	}
}

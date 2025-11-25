package mag.practice;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import cucumber.api.java.en.*;
import local.resource.BaseClass;

public class ReportationClass extends BaseClass {
	
	public Actions mgr;

	
	@Given("you are in the official site of Kuwait Air Ways")
	public void you_are_in_the_official_site_of_Kuwait_Air_Ways() {
		
       browserLaunch();

       urlLaunch("https://www.kuwaitairways.com/en");

       impTime(10);

       screenMax();

	}

	@When("Next Give your all personal details")
	public void next_Give_your_all_personal_details() throws InterruptedException, AWTException {
		
        mgr=new Actions (driver);
		
		mgr.moveToElement(driver.findElement(By.xpath("//a[@class='nav-link dropdown-toggle focus-within' or text()='Plan & Book']"))).perform();
		Thread.sleep(3000);
		mgr.click().perform();
		
		
		mgr.click(driver.findElement(By.xpath("//a[@alt='Book a flight']"))).perform();
		
		Thread.sleep(3000);
		
		mgr.moveToElement(x("//input[@id='radio2' or @value='O']")).perform();
		mgr.click().perform();
		
		Thread.sleep(1000);	
		clickWeb(x("(//*[text()='Departure city'])[2]"));//.perform();
		Thread.sleep(1000);
		//mgr.click(x("//input[@class='select2-search__field' or @aria-owns='select2-seldcity1-results']")).sendKeys("KWI")perform();
		sendKeys(x("//input[@class='select2-search__field' or @aria-owns='select2-seldcity1-results']"), "KWI");
		
		Thread.sleep(1000);
		Robot ball=new Robot ();
		ball.keyPress(KeyEvent.VK_ENTER);  		ball.keyRelease(KeyEvent.VK_ENTER);
		
		
		mgr.click(x("(//*[text()='Arrival city'])[2]")).perform();
		Thread.sleep(1000);
		mgr.click(x("//input[@class='select2-search__field' or @aria-owns='select2-seldcity1-results']")).sendKeys("MAA").perform();
		
		Thread.sleep(1000);
		ball.keyPress(KeyEvent.VK_ENTER);  		ball.keyRelease(KeyEvent.VK_ENTER);
		
		Thread.sleep(2000);
		clickWeb(x("//input[@value='Proceed to booking']")); // Rapid Test pop-up
		
		clickWeb(x("//input[@class='calendar hasDatepicker']"));  // it's not a dropdown.
		
		Thread.sleep(2000);
		mgr.moveToElement(x("(//a[@class='ui-state-default' and text()='17'])[1]")).perform();
		
		mgr.click(x("(//a[@class='ui-state-default' and text()='17'])[1]")).perform();

	}

	@Then("repeat again")
	public void repeat_again() {
		WebElement three = driver.findElement(By.xpath("//select[@name='seladults']"));
		//WebElement three = x("//select[@name='seladults']");
		Select four=new Select (three);
		four.selectByVisibleText("3");
				
		mgr.moveToElement(x("//select[@name='selchildren']")).perform();
		mgr.click(x("//select[@name='selchildren']")).sendKeys("2").perform();
		
	}
}
		
		
//		driver.switchTo().frame(x("(//*[text()='Departure city'])[2]"));
//		WebElement wahid = x("//input[@class='select2-search__field' or @aria-owns='select2-seldcity1-results']");
//		Select nv=new Select (wahid);
//		nv.selectByIndex(9);
		
		
//		mgr.moveToElement(x("//select[@name='seladults']")).perform();
//		mgr.click(x("//select[@name='seladults']")).sendKeys("2").perform();
		
		
//		Thread.sleep(1000);
//		mgr.click(x("")).perform();

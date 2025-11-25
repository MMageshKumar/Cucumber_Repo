package mag.practice;

import static org.testng.Assert.assertTrue;

import java.time.Duration;
import java.time.Instant;

import cucumber.api.java.en.*;
import local.resource.BaseClass;

public class TargetStepDefinition extends BaseClass {
	
	
	@Given("Already in the target page")
	public void already_in_the_target_page() {
		
		 browserLaunch();

	       urlLaunch("https://www.target.com/");

	       impTime(10);

	       screenMax();
	}

	@When("Select the product what you want")
	public void select_the_product_what_you_want() {
		
//		clickWeb(x("//input [@id=('search')]"));
	   
		sendKeys(x("//input [@id=('search')]"),"mens Levis shoes");
		clickWeb(x("//button [@type=('submit')]"));
		
		//clickWeb(x("(//div[@class=('ProductCardImage__PictureSecondary-sc-rhvnbj-1 fkMunx')])[1]"));
	// Power pathallya...
		javascriptClick(x("(//div[@class=('ProductCardImage__PictureSecondary-sc-rhvnbj-1 fkMunx')]) [3]"));
		
	}

	@When("That way go to the addto cart")
	public void that_way_go_to_the_addto_cart() throws InterruptedException {
		
		Instant ek = Instant.now();
		
		Thread.sleep(4000);
		
		javascriptClick(x("//button[text()=('Add to cart')]"));
		
		javascriptClick(x("//a[text()=('View cart & check out')]"));
		
		javascriptClick(x("//button[text()=('Check out')]"));
	   
		Instant theen = Instant.now();
		
		Duration thou = Duration.between(ek, theen);
		System.out.println("timeing"+thou.toMillis());
	}

	@Then("if reach the login page close the browser with JVM")
	public void if_reach_the_login_page_close_the_browser_with_JVM() {
	   
	}


}

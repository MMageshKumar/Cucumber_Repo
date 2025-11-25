package local.resource;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass { 
	
public static WebDriver driver;
	
	public static void browserLaunch() 
	{
        WebDriverManager.chromedriver().setup();  //-->Browser launch
		
	     driver= new ChromeDriver ();  //--->Method and logic caller object (no relation with browser)
	}
	
	static public void urlLaunch(String url)
	{
		driver.get(url);
	}
	
	
	public static void impTime(int Sec) 
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Sec));
	}
	
	public static WebElement x (String DomwithDoubleCodes) // in mouse action ask webelement return
	{
		return driver.findElement(By.xpath(DomwithDoubleCodes));
	}
	
	
	public static void screenMax()
	{
		driver.manage().window().maximize();
	}
	
//	WebElement one=driver.findElement(by.xpath("//tagname[@attributename='value']"));
//	one.sendkeys("nakamura")  ----> next update below
	public static void sendKeys(WebElement X,String Type) //X or POM object.method)
	{
		X.sendKeys(Type);
	}
	
	
	public static void clickWeb(WebElement X)
	{
		X.click();
	}
	
	
	
	
	public static String getAttribute(WebElement X) 
	{
		return X.getAttribute("value");  
	}
	
	public static String getText(WebElement X)
	{
		return X.getText();
		
	}
	
	public static String getCurrentUrl()
	{
		return driver.getCurrentUrl();
	}
	
	public static void browserClose() 
	{
		driver.quit();
	}
	
	public static void createFile(String string) 
	{
		File f = new File (string);
		//boolean fc= f.createNewFile();
		//System.out.println(fc);
		
	}
	
	public static void screenShotFull (String Location) throws IOException
	{
		TakesScreenshot wahid=(TakesScreenshot) driver ;
		File one = wahid.getScreenshotAs(OutputType.FILE);
		
		File two=new File (Location);
		FileUtils.copyFile(one, two);	
	}
	
	public static void screenShotElement (String Location, WebElement X) throws IOException
	{
		TakesScreenshot wahid=(TakesScreenshot) driver ;
		
		File five = X.getScreenshotAs(OutputType.FILE);
		
		File two=new File (Location);
		two.createNewFile();
		FileUtils.copyFile(five, two);	
	}

	public static Actions mouseaction()
	{
		Actions mouse=new Actions (driver);
		return mouse;
	}
	
	public static Robot robotkeyboard () throws AWTException
	{
		Robot key=new Robot ();
		return key;
	}
	
	public static void javascriptSendkeys (WebElement X, String Type)
	{
		JavascriptExecutor vayal=(JavascriptExecutor) driver; 
		vayal.executeScript("arguments[0].setAttribute('value',"+Type+")", X);
	}
	
	
	public static void javascriptClick (WebElement X)
	{
		JavascriptExecutor vayal=(JavascriptExecutor) driver; 
		vayal.executeScript("arguments[0].click()", X);
	}
	
	public static void javascriptGetAttripute (WebElement X)
	{
		JavascriptExecutor vayal=(JavascriptExecutor) driver;
		
		Object four1 = vayal.executeScript("return arguments[0].getAttribute('value')", X);
		System.out.println(four1);
	}
	
	
}

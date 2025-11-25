package local.resource;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

public class POMHelp extends BaseClass { 
	
	public POMHelp() 
	{
		PageFactory.initElements(driver, this);	
	}
	
	//@FindBy(id="email")             //--->this way to protect webelement 
	@FindBys 
	( { @FindBy(id="email"),@FindBy(xpath="//input[@name='email']") //---> like AND gate		
	  } )
	private WebElement Username;
	
	//@FindBy(id="pass")
	@FindAll
	({ @FindBy(id="pass"),@FindBy(id="give any rng")   //---> works like OR gate
	})
	private WebElement Password;
	
	@FindBy(xpath="//button[@name='login']")  
	private WebElement Login;


	public WebElement getUsername()
	{
		return Username;
	}

	public WebElement getPassword() 
	{
		return Password;
	}

	public WebElement getLogin() 
	{
		return Login;
	}


}

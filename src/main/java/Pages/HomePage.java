package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	//WebDriver driver-This is a class-level declaration of the WebDriver instance.
	//It allows this class (in this case, likely a HomePage class) to use the driver to interact with the browser.
	WebDriver driver;
	
	
	//This is a constructor method that gets called when you create a new instance of the HomePage class.
	public HomePage(WebDriver driver) {
		
		this.driver= driver;
		
		//PageFactory.initElements(driver, this)-This initializes the WebElements in the class using the PageFactory.
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id="nav-link-accountList")
	private WebElement signIn;
	
	public void ClickOnAccountandlistOption() {
		signIn.click();
	}
	
	
	

}

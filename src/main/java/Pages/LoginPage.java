package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(name="email")
	private WebElement emailField;
	
	@FindBy(xpath="//input[@type='submit']")
	private WebElement submit;
	
	@FindBy(name="password")
	private WebElement passwordText;
	
	@FindBy(xpath="//input[@type='submit']")
	private WebElement signin;
	
	@FindBy(xpath="//h2[text()='Top picks for you']")
	private WebElement loginsuccessfultext;
	
	
	public void Enteremailaddress(String emailText) {
		emailField.sendKeys(emailText);
	}
	public void clickOnContinue() {
		submit.click();
	}
	public void EnterPassword(String passwordText) {
		emailField.sendKeys(passwordText);
	}
	public void clickOnSignin() {
		signin.click();
	}
	public String Actualmessageforloginsuccessfully() {
		return loginsuccessfultext.getText();
	}
	

}

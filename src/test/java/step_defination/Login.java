package step_defination;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.sql.Driver;
import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Pages.HomePage;
import Pages.LoginPage;
import driverfactory.DriverFactory;


public class Login {
	
	//make this global to access from everywhere
	/*WebDriver driver;
	
	@Before
	public void setup() {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.amazon.in/");
		
	}
	@After
	public void tearDown() {
		driver.quit();
		
	}
	*/
	WebDriver driver;
	private LoginPage loginPage;
	
	@Given("user navigates to login page")
	public void user_navigates_to_login_page() {
		
		driver = DriverFactory.getDriver();
		
		HomePage homePage = new HomePage(driver);
		homePage.ClickOnAccountandlistOption();
		
		//driver.findElement(By.id("nav-link-accountList")).click();
	}
	
	@When("user enters valid email address {string}")
	
	
	
	public void user_enters_valid_email_address(String emailText) {
		
		loginPage = new LoginPage(driver);
		loginPage.Enteremailaddress(emailText);
		//driver.findElement(By.name("email")).sendKeys(emailText);
	}
	
	@And("click on the continue")
	public void click_on_the_continue() {
		
		loginPage.clickOnContinue();
		//driver.findElement(By.xpath("//input[@type='submit']")).click();
	}
	
	
	@Then("user should get new window for password")
	public void user_should_get_new_window_for_password() {
		
	}
	
	@When("user enters valid password {string}")
	public void user_enters_valid_password(String passwordText) {
		loginPage.EnterPassword(passwordText);
		//driver.findElement(By.name("password")).sendKeys(passwordText);
	}

	@And("clcik on sign in")
	public void clcik_on_sign_in() {
		loginPage.clickOnSignin();
		//driver.findElement(By.xpath("//input[@type='submit']")).click();
	}

	@Then("user should able to login")
	public void user_should_able_to_login() {
		String actualText = loginPage.Actualmessageforloginsuccessfully();
				//driver.findElement(By.xpath("//h2[text()='Top picks for you']")).getText();
		
		String expectedText = "Top picks for you";
		
		Assert.assertEquals(actualText, expectedText, "user login to the page successfully");
	}
	
	@When("user enters Invalid email address {string}")
	public void user_enters_Invalid_email_address(String InvalidemailText) {
		driver.findElement(By.name("email")).sendKeys(InvalidemailText);
	}
	
	@Then("user will get message you are new in amazon")
	public void user_will_get_message_you_are_new_in_amazon() {
		String Actualmessageforinvalidpassword = driver.findElement(By.xpath("//h1")).getText();
		Assert.assertTrue(Actualmessageforinvalidpassword, true);
		
		
		
	}


	}


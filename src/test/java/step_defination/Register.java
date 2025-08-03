package step_defination;

import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import driverfactory.DriverFactory;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Register {
	WebDriver driver;
	
	@Given("user navigate to register page to create account")
	public void user_navigate_to_register_page_to_create_account() {
		driver = DriverFactory.getDriver();
		
		driver.findElement(By.xpath("//*[@id='nav-link-accountList']/button")).click();
		driver.findElement(By.xpath("//*[@id=\"nav-flyout-ya-newCust\"]/a")).click();
	    driver.findElement(By.xpath("//*[@id=\"ab-registration-ingress-link\"]")).click();
	}

	@When("user enters below details into the field")
	public void user_enters_below_details_into_the_field(DataTable dataTable) {
		Map<String, String> dataMap = dataTable.asMap(String.class,String.class);
		
	    driver.findElement(By.id("businessEmail-field-id")).sendKeys(dataMap.get("Email"));
	    driver.findElement(By.id("submit-email")).click();
	    driver.findElement(By.id("ap_customer_name")).sendKeys(dataMap.get("Your_name"));
	    driver.findElement(By.id("ap_password")).sendKeys("Password");
	    driver.findElement(By.id("ap_password_check")).sendKeys("Password_again");
	    
	    
	}

	@And("click on next step")
	public void click_on_next_step() {
		
		 driver.findElement(By.id("continue")).click();
	  	}
	

	@Then("user should able to get message your account created successfully")
	public void user_should_able_to_get_message_your_account_created_successfully() {
	    
	}




}

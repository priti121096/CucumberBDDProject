package driverfactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {
	static WebDriver driver;
	
	public static WebDriver initializeBrowser(String browserName) {
		
		
		if(browserName.equalsIgnoreCase("chrome")) {
			
			driver = new ChromeDriver();
			
		}else if (browserName.equalsIgnoreCase("firefox")) {
			
		   driver = new FirefoxDriver();
			
		}else if (browserName.equalsIgnoreCase("edge")) {
			
		   driver = new EdgeDriver();
		}
		return driver;
		
		
	}
	public static WebDriver getDriver() {
		return driver;	
	}
	
	

}

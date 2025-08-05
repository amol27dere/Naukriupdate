package Utilities;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class baseClass {
	
	public WebDriver driver;
	public void invokeBrowser(String BrowserName) {
		
		if(BrowserName.equalsIgnoreCase("chrome")) {
			driver= new ChromeDriver();
		}else if (BrowserName.equalsIgnoreCase("firefox")) {
			driver= new FirefoxDriver();
		}else {
			driver= new EdgeDriver();
		}
		driver.manage().window().maximize();
		driver.get("https://www.naukri.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10000l));
		
	}

}

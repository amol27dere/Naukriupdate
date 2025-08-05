package Utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class utils {

		public static void TakeScreenshot(WebDriver driver) throws IOException {
			 String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
			
			File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			File dest = new File("C:\\Users\\Amol\\eclipse-workspace2\\NaukriUpdates\\target\\Screenshots"+timestamp+".png");
			FileHandler.copy(src, dest);
		}
		
		
	

}

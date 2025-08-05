package Utilities;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class wrap {
	
	
	protected void click(WebElement element) {
		element.click();
	}
	
	protected void enterData(WebElement element,String data) {
		
		element.sendKeys(data);
	}
	
	protected void scrolltillElement(WebElement element,WebDriver driver) {
		JavascriptExecutor js =  (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true);", element);
	}
	
	protected String getText(WebElement element) {
		String value=element.getText();
		
		return value;
	}

}

package Pages;

import javax.xml.xpath.XPath;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utilities.wrap;

public class homePage extends wrap {
	
	
	@FindBy (xpath = "(//img[contains(@alt,'profile')])[1]") private WebElement profileBTN;
	@FindBy (xpath="//a[contains(text(),'& Update ')]") private WebElement updateProfileBTN;
	
	
	public homePage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}
	
	
	public void clickOnProfileIMG() {
		
		click(profileBTN);
	}
	
	public void clickOnupdateProfileBTN() {
		click(updateProfileBTN);
	}
	

}

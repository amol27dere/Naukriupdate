package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utilities.wrap;

public class LoginPage extends wrap{
	
	
	@FindBy (xpath = "//a[@id='login_Layer']") private WebElement loginBTN;
	@FindBy (xpath ="//input[contains(@placeholder,'Username')]") private WebElement usernameFeild;
	@FindBy (xpath = "//input[contains(@placeholder,'password')]") private WebElement passFeild;
	@FindBy (xpath="//button[text()='Login']") private WebElement loginBTN1;
	
	
	public LoginPage(WebDriver driver){
		
		PageFactory.initElements(driver, this);
	}
	
	public void clickOnLoginBtn() {
		loginBTN.click();
	}
	public void enterUserName(String username) {
		usernameFeild.sendKeys(username);
	}
	public void enterPassword(String enterPassword) {
		passFeild.sendKeys(enterPassword);
	}
    public void clickOnLoginBTN1() {
    	loginBTN1.click();
    }
}

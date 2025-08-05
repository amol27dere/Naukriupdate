package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utilities.wrap;

public class profilePage  extends wrap{
	
	@FindBy (xpath = "(//span[contains(text(),'Resume headline')])[2]/following-sibling::span") private WebElement resumeHeadlineedit;
	@FindBy (xpath="//textarea[@id='resumeHeadlineTxt']") private WebElement resumeHeadlineTxt;
	@FindBy (xpath = "//button[text()='Save']") private WebElement saveBTN;
	@FindBy (xpath = "//span[contains(text(),'Profile last updated')]//span") private WebElement profileUpdateStatus;
	
	WebDriver driver;
	
	public profilePage(WebDriver driver1) {
		PageFactory.initElements(driver1, this);
		driver=driver1;
	}
	
	
	public void scrolltoResumenHeadline() {
		scrolltillElement(resumeHeadlineedit, driver);
	}
	
	public void clickonresumeHeadlineeditBTN() {
		click(resumeHeadlineedit);
		
	}
	
	public void getAndEnterText() {
		String value=getText(resumeHeadlineTxt);
		
		if(value.endsWith(".")) {
			resumeHeadlineTxt.clear();
			resumeHeadlineTxt.sendKeys("QA Automation Expert | 4.5+ Years of Experience in Manual & Automation Testing | Java, Selenium, REST Assured, Cucumber | Domain Expertise in Life Insurance");
		}else {
			resumeHeadlineTxt.clear();
			resumeHeadlineTxt.sendKeys("QA Automation Expert | 4.5+ Years of Experience in Manual & Automation Testing | Java, Selenium, REST Assured, Cucumber | Domain Expertise in Life Insurance.");
		}
		
	}
	
	public void clickONsaveBTN() {
		click(saveBTN);
	}
	
	public String getCurrentStatus() {
		String status=getText(profileUpdateStatus);
		return status;
	}
	
	
}

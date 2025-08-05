package StepDefinations;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import Pages.LoginPage;
import Pages.homePage;
import Pages.profilePage;
import Utilities.baseClass;
import Utilities.utils;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;

public class stepsUpdateProfile extends baseClass {
	LoginPage login ;
	homePage home;
	profilePage profile;
	
	@Before 
	public void before () {
	
		
	}
	
	@Given("user navigated to Naukri website")
	public void user_navigated_to_naukri_website(){
		invokeBrowser("chrome");
		login = new LoginPage(driver);
		home= new homePage(driver);
		profile= new profilePage(driver);
		
		
	
	}

	@When("user enters {string} in field")
	public void user_enters_in_field(String string) {
		login.clickOnLoginBtn();
		login.enterUserName(string);
	   
	}

	@When("user enters {string} in field and clicks on login")
	public void user_enters_in_field_and_clicks_on_login(String string) {
		login.enterPassword(string);
		login.clickOnLoginBTN1();
	    
	}

	@When("user clicks on profile photo")
	public void user_clicks_on_profile_photo() {
		home.clickOnProfileIMG();
		
	    
	}

	@When("user clicks on View & Update Profile button")
	public void user_clicks_on_View_and_Update_Profile_button() {
	    home.clickOnupdateProfileBTN();
	}

	@When("user navigates and clicks on Resume Headline button")
	public void user_navigates_and_clicks_on_Resume_Headline_button() {
	    profile.scrolltoResumenHeadline();
	    profile.clickonresumeHeadlineeditBTN();
	}

	@When("user edits resume headline and clicks on save button")
	public void user_edits_resume_headline_and_clicks_on_save_button() {
	   profile.getAndEnterText();
	   profile.clickONsaveBTN();
		
	}

	@Then("verify Last Updated status is todays date")
	public void verify_last_updated_status_is_todays_date() throws IOException {
		String status= profile.getCurrentStatus();
		Assert.assertEquals(status, "Today");
		
		utils.TakeScreenshot(driver);
		
		
	    
	}
	@After
	public void tearDown() {
		driver.close();
	}

}

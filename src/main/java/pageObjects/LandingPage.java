package pageObjects;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponenets.AbstractComponent;

public class LandingPage extends AbstractComponent
{
	WebDriver driver;
 public LandingPage(WebDriver driver)
 {
	 super(driver);
	 this.driver=driver;
	 PageFactory.initElements(driver, this);
		
 }
 @FindBy(id="input-email")
 WebElement useremail;
 @FindBy(id="input-password")
 WebElement pasword;
 @FindBy (css="input[type='submit']")
 WebElement submit;
 public void login(String email,String password)
 {
	 useremail.sendKeys(email);
	 pasword.sendKeys(password);
	 submit.click();
	 
 }
 public void goTo(String url)
 {
	 driver.get(url);
 }
 
 
}

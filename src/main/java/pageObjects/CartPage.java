package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import AbstractComponenets.AbstractComponent;

public class CartPage extends AbstractComponent
{
	WebDriver driver;
 public CartPage(WebDriver driver)

 {
	 super(driver);
	 this.driver=driver;
	// PageFactory.initElements(driver,this);
 }
 By shoppincart =By.partialLinkText("Shopping Cart");
 By checkout = By.linkText("Checkout");
 public void  goToCart()
 
 {
	WebElement cart= waitForElementToClick(shoppincart);
	cart.click();
	scrollToElement(cart);
	 System.out.println("Navigated to Shopping Cart");
}
 public void checkoutM()
 {
	 WebElement co=waitForElementToClick(checkout);
	 co.click();
 }
 
 
 
 
 
}

package pageObjects;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import AbstractComponenets.AbstractComponent;
public class AllProducts extends AbstractComponent
{
  WebDriver driver;
  public AllProducts(WebDriver driver)
  {
	  super(driver);
	  this.driver= driver;
	  PageFactory.initElements(driver,this);
  }
  @FindBy (css=".product-thumb")
  List<WebElement>products;
  By productby=By.cssSelector(".product-thumb");
  By addToCart=By.cssSelector("button[onclick*='cart']");
  
  public List<WebElement> getAllProducts(By productsby)
  {
	  waitForElementToAppear(productsby);
	  return products;
  }
  
  public void addToCart(String prodName)
  {
	WebElement prod =	products.stream().filter(product->
		 product.findElement(By.cssSelector("h4")).getText().equals(prodName)).findFirst().orElse(null);
		prod.findElement(By.cssSelector("button[onclick*='cart']")).click();
  }
  
  
  
  
  
  
  
  
  
  
}

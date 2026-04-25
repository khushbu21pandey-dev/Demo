package AbstractComponenets;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AbstractComponent
{
WebDriver driver;
WebDriverWait wait;
public AbstractComponent(WebDriver driver)

{
	this.driver=driver;
	 this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	PageFactory.initElements(driver,this);
}
public void waitForElementToAppear(By FindBy)
{
	WebDriverWait  wait =new WebDriverWait(driver,Duration.ofSeconds(5));
	  wait.until(ExpectedConditions.visibilityOfElementLocated(FindBy));
}
public  WebElement waitForElementToClick(By FindBy)
{
	
	return wait.until(ExpectedConditions.elementToBeClickable(FindBy));
	 
}

	  public void scrollToElement(WebElement element) 
	  {
	        ((JavascriptExecutor) driver)
	                .executeScript("arguments[0].scrollIntoView(true);", element);
	    }

}	











package Opencart.cartt;
import java.time.Duration;
//import java.util.List;
import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import pageObjects.AllProducts;
import pageObjects.CartPage;
//import io.github.bonigarcia.wdm.WebDriverManager;
import pageObjects.LandingPage;
public class FullOpencartTest 
{
	@Test
 public void fullTestOrder()
	//public  static void main (String[] args)
 {
		String prodName="MacBook";
		//WebDriverManager.chromedriver().setup();
	//System.setProperty("webdriver.chrome.driver", "\"C:\\Users\\khush\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe\"");
		  WebDriver driver=new ChromeDriver();
		  driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  LandingPage land =new LandingPage(driver);
		  land.goTo("https://awesomeqa.com/ui/index.php?route=account/login");
		  land.login("khushi23pandey@gmail.com", "khushi23@");  
		  WebElement ele= driver.findElement(By.linkText("Laptops & Notebooks"));
		  Actions a =new Actions(driver);
		  a.moveToElement(ele).build().perform();
		  driver.findElement(By.linkText("Show All Laptops & Notebooks")).click();
		  AllProducts allprod=new AllProducts(driver);
		  allprod.addToCart(prodName);
		 //code to click on Shopping Cart
		  CartPage crtpge=new CartPage(driver);
		  crtpge.goToCart();
		  crtpge.checkoutM();
		 WebDriverWait wait4 = new WebDriverWait(driver, Duration.ofSeconds(10));
		 WebElement bill= wait4.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Step 2: Billing Details']")));
		  bill.click();
		 System.out.println("clicked on billing details");
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 try {
			    WebElement newAddr = driver.findElement(By.xpath("//input[@name='payment_address' and @value='new']"));
			    if (newAddr.isDisplayed()) newAddr.click();
			} catch (Exception e) {
			    System.out.println("Using existing address.");
			}
		 driver.findElement(By.id("input-payment-firstname")).sendKeys("Khushbu");
		 driver.findElement(By.id("input-payment-lastname")).sendKeys("Pandey");
		 driver.findElement(By.id("input-payment-address-1")).sendKeys("Gomti Nagar");
		 driver.findElement(By.id("input-payment-city")).sendKeys("Lucknow");
		 driver.findElement(By.id("input-payment-postcode")).sendKeys("226010");
		 Select cntry= new Select(driver.findElement(By.id("input-payment-country")));
		 cntry.selectByVisibleText("India");
		 Select rgn= new Select(driver.findElement(By.id("input-payment-zone")));
		 rgn.selectByVisibleText("Bihar");
		 driver.findElement(By.id("button-payment-address")).click();
		 System.out.println("clicked on the continue button");
		 System.out.println("I am writing Scripts on intelli j");
         driver.quit();
		 
		 

		}

		

	}



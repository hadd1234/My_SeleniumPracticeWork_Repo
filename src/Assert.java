import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assert 
{
	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.findElement(By.id("user-name")).click();
        driver.findElement(By.id("user-name")).clear();
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).click();
        driver.findElement(By.id("password")).clear();
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
       
        
        WebElement loginbtn = driver.findElement(By.id("login-button"));
        assertTrue(loginbtn.isDisplayed(), "Login button should be visible");
        driver.findElement(By.id("login-button")).click();
     //   driver.switchTo().alert().accept();
       //  WebElement loginerror = driver.findElement(By.cssSelector("h3[data-test='error']"));
       // assertTrue(loginerror.getText().contains("Username and password do not match"), "Wrong username or password");
        
        assertEquals(driver.getTitle(), "Swag Labs", "Page title not matched");
        assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html", "URL does not match");
        
        assertTrue(driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).isEnabled());
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        assertTrue(driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).isEnabled());
        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
        assertEquals(driver.findElement(By.className("shopping_cart_badge")).getText(), "2");
           
        
        driver.findElement(By.id("react-burger-menu-btn")).click();
        driver.findElement(By.id("logout_sidebar_link")).click();
        driver.quit();
        
	}
	
}

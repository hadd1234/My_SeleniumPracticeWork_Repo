package MouseAndKeyboard;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick 
{
	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/buttons");
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");
		
		Thread.sleep(2000);
		
		
		Actions a= new Actions(driver);
		a.doubleClick(driver.findElement(By.id("doubleClickBtn"))).click().build().perform();
		Thread.sleep(2000);
		assertEquals(driver.findElement(By.id("doubleClickMessage")).getText(), "You have done a double click");
		Thread.sleep(2000);
		
		driver.quit();		
	}

}

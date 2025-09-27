package MouseAndKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyBoardInput 
{

	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/automation-practice-form");
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");
		
		Thread.sleep(2000);
		Actions a = new Actions(driver);
		a.click(driver.findElement(By.id("firstName")))
		.keyDown(Keys.SHIFT)
		.sendKeys("harshad")
		.keyUp(Keys.SHIFT)
		.build().perform();
		
		Thread.sleep(2000);
		a.keyDown(Keys.TAB).keyUp(Keys.TAB)
		.click(driver.findElement(By.id("lastName"))).sendKeys("Deshpande").build().perform();
		Thread.sleep(2000);
		
		a.keyDown(Keys.ENTER).keyUp(Keys.ENTER).build().perform();
		Thread.sleep(2000);
		driver.quit();

	}

}

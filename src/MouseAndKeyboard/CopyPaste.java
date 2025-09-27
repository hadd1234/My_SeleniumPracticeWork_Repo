package MouseAndKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CopyPaste 
{
	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://text-compare.com/");
		driver.manage().window().maximize();
		Actions a= new Actions(driver);
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");
		
		driver.findElement(By.id("inputText1")).sendKeys("Text to copy and paste");
		Thread.sleep(2000);
		
		a.keyDown(driver.findElement(By.id("inputText1")), Keys.CONTROL).sendKeys("a").sendKeys("c").build().perform();
		Thread.sleep(2000);
		a.keyUp(driver.findElement(By.id("inputText1")), Keys.CONTROL).build().perform();
		Thread.sleep(2000);
		a.click(driver.findElement(By.id("inputText2"))).build().perform();
		Thread.sleep(2000);
		a.keyDown(driver.findElement(By.id("inputText2")), Keys.CONTROL).sendKeys("v").build().perform();
		Thread.sleep(2000);
		a.keyUp(driver.findElement(By.id("inputText2")), Keys.CONTROL).build().perform();
		Thread.sleep(2000);
		driver.quit();
		
		
	}

}

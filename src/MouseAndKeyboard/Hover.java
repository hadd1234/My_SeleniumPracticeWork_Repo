package MouseAndKeyboard;

 

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Hover 
{
	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/menu");
		driver.manage().window().maximize();
		WebDriverWait  wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		
		Actions a= new Actions(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Thread.sleep(1000);
		js.executeScript("window.scrollBy(0,500)");
		Thread.sleep(1000);
		a.moveToElement(driver.findElement(By.xpath("//a[normalize-space()='Main Item 2']"))).build().perform();
		Thread.sleep(1000);
		a.moveToElement(driver.findElement(By.xpath("//a[text()='SUB SUB LIST »']"))).click().build().perform();
		Thread.sleep(3000);
		WebElement subItem1 = driver.findElement(By.xpath("//a[normalize-space()='Sub Sub Item 1']"));
		wait.until(ExpectedConditions.elementToBeClickable(subItem1));
		a.moveToElement(driver.findElement(By.xpath("//a[normalize-space()='Sub Sub Item 1']"))).click().build().perform();
		Thread.sleep(1000);
		driver.quit();
		
	}
}

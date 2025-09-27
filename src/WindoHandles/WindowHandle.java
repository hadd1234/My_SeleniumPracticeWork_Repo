package WindoHandles;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandle 
{

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");
		driver.manage().window().maximize();
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,100)","");
		String parentHandle =driver.getWindowHandle();
		System.out.println("Parent WIndow Handle is: "+parentHandle);
		driver.findElement(By.id("newWindowBtn")).click();
		Set<String> handles=driver.getWindowHandles();
		System.out.println("Below are currently opened all windo handles");
		for(String handle:handles)
		{
			if(!handle.equals(parentHandle))
			{
				System.out.println(handle);
				driver.switchTo().window(handle);
				js.executeScript("window.scrollBy(0,100)","");
				driver.findElement(By.id("firstName")).sendKeys("Harshad");
				Thread.sleep(3000);
				driver.close();
			}
		}
		driver.switchTo().window(parentHandle);
		driver.findElement(By.id("name")).sendKeys("Deshpande");
		Thread.sleep(3000);
		driver.quit();

	}

}

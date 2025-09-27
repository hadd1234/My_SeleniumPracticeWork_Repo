import static org.testng.Assert.assertEquals;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class TabWindows
{
	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/windows");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//a[normalize-space()='Click Here']")).click();
		
		String parentHandle = driver.getWindowHandle();
		System.out.println(parentHandle);
		Set<String> handles = driver.getWindowHandles();
		for (String window : handles) 
		{
			if(!window.equals(parentHandle))
			{
				Thread.sleep(2000);
				driver.switchTo().window(window);
				Thread.sleep(2000);
				System.out.println(window);
				System.out.println("New window title is: "+driver.getTitle());
				assertEquals("New Window", driver.getTitle());
				Thread.sleep(2000);
				driver.close();
			}
		}
		Thread.sleep(2000);
		driver.switchTo().window(parentHandle);
		
		driver.quit();			
	}
}

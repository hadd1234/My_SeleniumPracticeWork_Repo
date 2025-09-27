package WindoHandles;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleMultipleWindows 
{

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");
		driver.manage().window().maximize();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		String parentHnadle =driver.getWindowHandle();
		js.executeScript("window.scrollBy(0,100)", "");
		driver.findElement(By.id("newWindowBtn")).click(); //https://www.hyrtutorials.com/p/basic-controls.html
		driver.findElement(By.id("newTabBtn")).click(); //https://www.hyrtutorials.com/p/alertsdemo.html
		driver.findElement(By.id("newTabsWindowsBtn")).click(); //https://www.hyrtutorials.com/p/contactus.html
		Set<String> handles = driver.getWindowHandles();
		for(String handle:handles)
		{
			if(!handle.equals(parentHnadle))
			{
				driver.switchTo().window(handle);
				String currUrl=driver.getCurrentUrl();
				System.out.println("Current window urls is: "+currUrl);
				System.out.println("Current window handler is: "+handle);
				if(currUrl.equals("https://www.hyrtutorials.com/p/basic-controls.html"))
				{	
					System.out.println(handle);
					js.executeScript("window.scrollBy(0,100)", "");
					driver.findElement(By.id("firstName")).sendKeys("Harshad");
					Thread.sleep(2000);
					driver.close();
				}
				else if (currUrl.equals("https://www.hyrtutorials.com/p/alertsdemo.html"))
				{
					System.out.println(handle);
					js.executeScript("window.scrollBy(0,100)", "");
					driver.findElement(By.id("alertBox")).click();
					driver.switchTo().alert().dismiss();
					Thread.sleep(2000);
					driver.close();					
				}
				else if(currUrl.equals("https://www.hyrtutorials.com/p/contactus.html"))
				{
					System.out.println(handle);
					js.executeScript("window.scrollBy(0,100)", "");
					driver.findElement(By.name("name")).sendKeys("Deshpande");
					Thread.sleep(2000);
					driver.close();
				}
			}
			
		}
		driver.switchTo().window(parentHnadle);
		Thread.sleep(2000);
		driver.quit();
		
	}

}

package WindoHandles;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewWindowTab {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		String googleHandle=driver.getWindowHandle();
		driver.findElement(By.name("q")).sendKeys("hyr tutorials");
		Thread.sleep(2000);
		
		driver.switchTo().newWindow(WindowType.TAB);
		String faceBookHandle=driver.getWindowHandle();
		driver.navigate().to("https://www.facebook.com/");
		driver.findElement(By.id("email")).sendKeys("xyz@gmail.com");
		Thread.sleep(2000);
		
		driver.switchTo().window(googleHandle);
		driver.findElement(By.name("q")).clear();
		driver.findElement(By.name("q")).sendKeys("Selenium");
		Thread.sleep(2000);
		driver.close();
		
		driver.switchTo().window(faceBookHandle);
		driver.navigate().to("https://www.facebook.com/");
		driver.findElement(By.id("email")).sendKeys("abc@gmail.com");
		Thread.sleep(2000);
		driver.close();
		
		driver.quit();

	}

}

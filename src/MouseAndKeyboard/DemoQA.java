package MouseAndKeyboard;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DemoQA 
{

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://demoqa.com/text-box");
		driver.manage().window().maximize();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		Actions a = new Actions(driver);
		
		js.executeScript("window.scrollBy(0,100)", "");  
		//driver.findElement(By.xpath("//span[normalize-space()='Text Box']")).click();
		a.click(driver.findElement(By.xpath("//input[@id='userName']")))
		.sendKeys("Harshad Deshpande")
		.sendKeys(Keys.TAB)
		.sendKeys("hadd1234@gmal.com");
		
	}

}

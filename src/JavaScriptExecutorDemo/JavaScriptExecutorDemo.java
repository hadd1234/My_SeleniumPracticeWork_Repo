package JavaScriptExecutorDemo;

import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecutorDemo {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize(); 
		
		//Alternative of sendKey method
		WebElement inputbox=driver.findElement(By.id("name"));		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].setAttribute('value','Harshad')", inputbox);
		
		WebElement rdoButton=driver.findElement(By.id("male"));
		js.executeScript("arguments[0].click()", rdoButton);

	}

}

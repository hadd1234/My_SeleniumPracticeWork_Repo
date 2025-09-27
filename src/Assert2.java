import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.util.ArrayList;

import org.apache.poi.sl.usermodel.TabStop.TabStopType;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.asserts.SoftAssert;

public class Assert2 {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/checkboxes");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[1]")).click();
		assertTrue(driver.findElement(By.xpath("//input[1]")).isSelected());
		
		((JavascriptExecutor) driver).executeScript("window.open()");
		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(1));
		driver.get("https://the-internet.herokuapp.com/dropdown");
		Select dropown = new Select(driver.findElement(By.id("dropdown")));
		dropown.selectByVisibleText("Option 2");
		assertEquals(dropown.getFirstSelectedOption().getText(), "Option 2");
		
		((JavascriptExecutor) driver).executeScript("window.open()");
		tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(2));
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();
		org.openqa.selenium.Alert alert=  driver.switchTo().alert();
		assertEquals(alert.getText(), "I am a JS Alert");
		alert.accept();
		
		((JavascriptExecutor) driver).executeScript("window.open()");
		tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(3));
		driver.get("https://www.saucedemo.com/");
		SoftAssert softassert = new SoftAssert();
		softassert.assertTrue(driver.getTitle().contains("Labs"));
		softassert.assertTrue(driver.findElement(By.id("login-button")).isEnabled());
		softassert.assertAll();
		
		for (String handle : tabs)
		{
			driver.switchTo().window(handle);
			driver.close();
		}

	}

}

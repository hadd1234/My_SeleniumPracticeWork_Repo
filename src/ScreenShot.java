import java.io.File;
import java.io.IOException;
import java.security.PublicKey;
import java.sql.Driver;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenShot 
{	
	WebDriver driver;
	@Before
	public void setup() throws InterruptedException
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/login");
		Thread.sleep(4000);
	}
	
	@Test
	public void test1() throws InterruptedException, IOException
	{
		
		
		WebElement userName = driver.findElement(By.id("username"));
		userName.sendKeys("tomsmith");
		
		WebElement userPassword = driver.findElement(By.id("password"));
		userPassword.sendKeys("SuperSecretPassword!");
		
		WebElement btnLogin = driver.findElement(By.xpath("//i[@class='fa fa-2x fa-sign-in']"));
		btnLogin.click();
		
		Thread.sleep(4000);
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File scrFile = ts.getScreenshotAs(OutputType.FILE);
		String timeStamp =new SimpleDateFormat("_YYYYDDMM_hhmmss").format(new Date());
		String filename = "IMG"+timeStamp+".png";
		FileUtils.copyFile(scrFile, new File(filename));
		
		
		WebElement btnLogout = driver.findElement(By.xpath("//a[@class='button secondary radius']"));
		btnLogout.click();
				
	}
	@After
	public void tear_Down()
	{
		driver.quit();
	}
}

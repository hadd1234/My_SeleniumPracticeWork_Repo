package Dropdown;
import java.util.Date;
import java.util.List;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import org.openqa.selenium.WebElement;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoCompleteDropDown 
{

	public static void main(String[] args) throws InterruptedException, IOException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//textarea[@id='APjFqb']")).sendKeys("Selenium");
		Thread.sleep(500);

		List<WebElement> options = driver.findElements(By.xpath("//ul[@role='listbox']//li//div[@role='option']"));
		System.out.println("Size of dropdown is: "+options.size());
		for(WebElement op:options)
		{
			String srch=op.getText();
			if(srch.equals("selenium webdriver"))
			{
				op.click();
				Thread.sleep(500);
				break;
			}
		}
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File srcFile= ts.getScreenshotAs(OutputType.FILE);
		String folderPath=System.getProperty("user.dir")+"/ScreenShots/";
		File folder = new File(folderPath);
		if(!folder.exists())
		{
			folder.mkdirs();
		}
		String timeStamp= new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		String fileName= folderPath+"_IMG"+timeStamp+".png";
		FileUtils.copyFile(srcFile, new File(fileName));
		driver.quit();
		
	}

}

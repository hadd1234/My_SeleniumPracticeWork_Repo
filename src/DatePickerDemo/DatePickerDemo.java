package DatePickerDemo;

import java.text.ParseException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DatePickerDemo {

	public static void main(String[] args) throws ParseException, InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		driver.findElement(By.xpath("//span[normalize-space()='Leave']")).click();
		
		//Current Date
		Utils util = new Utils();
		driver.findElement(By.xpath("//label[normalize-space()='From Date']//following::div[@class='oxd-date-input'][1]")).click();
		Thread.sleep(2000);
		util.selDate(driver, "14/September/2025", "dd/MMM/yyyy");
		Thread.sleep(2000);
		
		//Past Date
		driver.findElement(By.xpath("//label[normalize-space()='From Date']//following::div[@class='oxd-date-input'][1]")).click();
		Thread.sleep(2000);
		util.selDate(driver, "11/June/2022", "dd/MMM/yyyy");
		Thread.sleep(2000);
	
		//Future date Date
		driver.findElement(By.xpath("//label[normalize-space()='From Date']//following::div[@class='oxd-date-input'][1]")).click();
		Thread.sleep(2000);
		util.selDate(driver, "11/October/2025", "dd/MMM/yyyy");
		Thread.sleep(2000);
		
		driver.quit();
	}

}

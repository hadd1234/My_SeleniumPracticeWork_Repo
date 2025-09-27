package Calender;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelectAnyDate
{
	public static void main(String[] args) throws Exception 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/p/calendar-practice.html");
		driver.manage().window().maximize();
		Utils setDate = new Utils();
		
		//CurrentDate
		driver.findElement(By.id("second_date_picker")).click();
		Thread.sleep(1000);
		setDate.selectDate(driver, "05/June/2025", "dd/MMM/yyyy");
		Thread.sleep(5000);
		
		//PastDate
		driver.findElement(By.id("second_date_picker")).click();
		Thread.sleep(1000);
		setDate.selectDate(driver, "05/June/2012", "dd/MMM/yyyy");
		Thread.sleep(5000);
		
		//FutureDate
		driver.findElement(By.id("second_date_picker")).click();
		Thread.sleep(1000);
		setDate.selectDate(driver, "05/June/2031", "dd/MMM/yyyy");
		Thread.sleep(5000);	
		
		driver.quit();
	}


}

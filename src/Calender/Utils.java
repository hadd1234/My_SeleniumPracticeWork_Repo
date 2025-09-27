package Calender;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Utils 
{
	public void selectDate(WebDriver driver, String targetDate, String DateFormat) throws Exception 
	{
		SimpleDateFormat targetDateFormat = new SimpleDateFormat(DateFormat);
		targetDateFormat.setLenient(false);
		Calendar calender = Calendar.getInstance();
		try {			
			Date formatterdDate =  targetDateFormat.parse(targetDate);
			System.out.println(formatterdDate);
			calender.setTime(formatterdDate);
			int targetDay = calender.get(Calendar.DAY_OF_MONTH);
			int trgetMonth = calender.get(Calendar.MONTH);
			int targetYear = calender.get(Calendar.YEAR);
			
			String actualDate = driver.findElement(By.className("ui-datepicker-title")).getText();
			calender.setTime((new SimpleDateFormat("MMM yyyy")).parse(actualDate));
			
			int actualMonth = calender.get(Calendar.MONTH);
			int actualYear = calender.get(Calendar.YEAR);
			
			while ((trgetMonth < actualMonth)||(targetYear < actualYear))
			{
				driver.findElement(By.className("ui-datepicker-prev")).click();
				actualDate = driver.findElement(By.className("ui-datepicker-title")).getText();
				calender.setTime((new SimpleDateFormat("MMM yyyy")).parse(actualDate));
				
				actualMonth = calender.get(Calendar.MONTH);
				actualYear = calender.get(Calendar.YEAR);
			}
			
			while ((trgetMonth > actualMonth)||(targetYear > actualYear))
			{
				driver.findElement(By.className("ui-datepicker-next")).click();
				actualDate = driver.findElement(By.className("ui-datepicker-title")).getText();
				calender.setTime((new SimpleDateFormat("MMM yyyy")).parse(actualDate));
				
				actualMonth = calender.get(Calendar.MONTH);
				actualYear = calender.get(Calendar.YEAR);
			}
			driver.findElement
			(By.xpath("//table[@class='ui-datepicker-calendar']//td[not(contains(@class,'ui-datepicker-other-month'))]//a[text()="+targetDay+"]")).click();
			
			
		} catch (ParseException e) 
		{
			throw new Exception("Invalid date is provided. Please check the date");
		}

	}

}

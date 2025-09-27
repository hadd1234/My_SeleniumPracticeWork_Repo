package DatePickerDemo;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Utils 
{
	public void selDate(WebDriver driver, String Date, String targetdateFormat) throws ParseException 
	{
		Calendar calender= Calendar.getInstance();
		
		SimpleDateFormat targetDateFormat = new SimpleDateFormat(targetdateFormat);
		targetDateFormat.setLenient(false);
		Date targetDate= targetDateFormat.parse(Date);
		calender.setTime(targetDate);
		int targetDay =calender.get(calender.DAY_OF_MONTH);
		int targetMonth=calender.get(calender.MONTH);
		int targetYear=calender.get(calender.YEAR);
		System.out.println("Target date is: "+targetDate);
		System.out.println("TargetDay=>"+targetDay+" TargetMonth=>"+targetMonth+" TargetYear=>"+targetYear);
		
		SimpleDateFormat actualDateFormat = new SimpleDateFormat("MMM yyyy");
		String displayedMonth = driver.findElement(By.xpath("//ul[@class='oxd-calendar-selector']//div[@class='oxd-calendar-selector-month-selected']//p")).getText();
		String displayedYear = driver.findElement(By.xpath("//ul[@class='oxd-calendar-selector']//div[@class='oxd-calendar-selector-year-selected']//p")).getText();
		Date ActualDate =actualDateFormat.parse(displayedMonth+" "+displayedYear);
		calender.setTime(ActualDate);
		int actualMonth=calender.get(calender.MONTH);
		int actualYear=calender.get(calender.YEAR);
		System.out.println("ActualMonth=>"+actualMonth+" ActualYear=>"+actualYear);
		
		while(targetMonth<actualMonth || targetYear<actualYear)
		{
			driver.findElement(By.xpath("//button[@class='oxd-icon-button']//i[@class='oxd-icon bi-chevron-left']")).click();
			String displayedMonth1 = driver.findElement(By.xpath("//ul[@class='oxd-calendar-selector']//div[@class='oxd-calendar-selector-month-selected']//p")).getText();
			String displayedYear1 = driver.findElement(By.xpath("//ul[@class='oxd-calendar-selector']//div[@class='oxd-calendar-selector-year-selected']//p")).getText();
			calender.setTime((new SimpleDateFormat("MMM yyyy")).parse(displayedMonth1+" "+displayedYear1));
			actualMonth=calender.get(calender.MONTH);
			actualYear=calender.get(calender.YEAR);
		}
		while(targetMonth>actualMonth || targetYear>actualYear)
		{
			driver.findElement(By.xpath("//i[@class='oxd-icon bi-chevron-right']")).click();
			String displayedMonth2 = driver.findElement(By.xpath("//ul[@class='oxd-calendar-selector']//div[@class='oxd-calendar-selector-month-selected']//p")).getText();
			String displayedYear2 = driver.findElement(By.xpath("//ul[@class='oxd-calendar-selector']//div[@class='oxd-calendar-selector-year-selected']//p")).getText();
			calender.setTime((new SimpleDateFormat("MMM yyyy")).parse(displayedMonth2+" "+displayedYear2));
			actualMonth=calender.get(calender.MONTH);
			actualYear=calender.get(calender.YEAR);
		}
		driver.findElement(By.xpath("//div[@class='oxd-calendar-dates-grid']//div[text()='"+targetDay+"']")).click();
	}
}

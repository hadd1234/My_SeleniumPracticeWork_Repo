package Dropdown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import java.util.List;

public class SelectDropDown 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize(); 
		
		//select drop down using select class
		WebElement drpCountryEle =driver.findElement(By.xpath("//select[@id='country']"));
		Select select= new Select(drpCountryEle);
		select.selectByVisibleText("France");
		select.selectByValue("japan");
		select.selectByIndex(5);
		List<WebElement> Options=select.getOptions();
		System.out.println("Count of all options in drop down"+Options.size());
		System.out.println("ALl options in drop down using for loop");
		for(int i=0;i<Options.size();i++)
		{
			System.out.println(Options.get(i).getText());			
		}
		System.out.println("ALl options in drop down using foreach loop");
		for(WebElement OP:Options)
		{
			System.out.println(OP.getText());
		}
		
		
		//driver.quit();
	}

	

}

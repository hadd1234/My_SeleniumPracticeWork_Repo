package Dropdown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BootStrapDropdown 
{
	public static void main(String[] args) 
	{

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://preview.colorlib.com/theme/bootstrap/multiselect-15/?_gl=1*gpzhk6*_ga*MTAxMjEwNDg4My4xNzU3Mzg3NDYw*_ga_SEKJ4E9T4H*czE3NTczODc0NTkkbzEkZzEkdDE3NTczODc1ODkkajQ5JGwwJGgwJGRiMTdqdU1vUVRZNDFwY1Y4aE84SE5GMUt2Z3QzUm5ZQmJB");
		driver.manage().window().maximize();
		
		//1) Select single value in drop down.
		driver.findElement(By.xpath("//div[@id='ms-list-1']//button")).click(); // open dropdown
		driver.findElement(By.xpath("//input[@id='ms-opt-3']")).click(); //select single option
		
		//2) Display size of dropdown and print all options
		List<WebElement> options =driver.findElements(By.xpath("//div[@Class='ms-options']//label"));// get all lables in dropdown
		System.out.println("Size of ddropdown is:"+options.size());
		System.out.println("Display All options");
		for(WebElement op:options)
		{
			System.out.println(op.getText()); //Print all options
		}
		
		//3) Select muiltiple options in dropdown
		for(WebElement op:options)
		{
			String option=op.getText();
			if(option.equals("New Mexico")||option.equals("Ohio"))
			{
				op.click();
			}
		}
		
		
		
	}

}

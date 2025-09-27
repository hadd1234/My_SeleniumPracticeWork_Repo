import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestException extends Exception 
{
	public TestException(String message)
	{
		super(message);
	}
	public static void validateTitle(WebDriver driver, String expectedTitle) throws TestException
	{
		String actualTitle=driver.getTitle();
		if(!actualTitle.equals(expectedTitle))
		{
			throw new TestException("Actual tile is: "+actualTitle+" and Expected title is: "+expectedTitle);
		}
	}

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		try
		{
			String expectedTitle = "Googlee";
			validateTitle(driver, expectedTitle);
			
		}catch (TestException e) 
		{
			System.out.println("Page title is not matching => "+e);
		}
		driver.quit();
	}

}

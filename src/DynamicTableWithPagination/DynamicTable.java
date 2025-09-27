package DynamicTableWithPagination;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;
import org.openqa.selenium.WebElement;


public class DynamicTable 
{

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		driver.findElement(By.xpath("//span[normalize-space()='PIM']")).click();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,200)", "");
		
		//List<WebElement> pagination=driver.findElements(By.xpath("//ul[@class='oxd-pagination__ul']//button"));
		int noOfPages=driver.findElements(By.xpath("//ul[@class='oxd-pagination__ul']//button")).size()-1;
		System.out.println("Total number of pages "+noOfPages);
		js.executeScript("window.scrollTo(0,document.body.scrollHeight)", "");
		
		for(int p=1;p<=noOfPages;p++)
		{
			if(p>1)
			{
				WebElement activePage=driver.findElement(By.xpath("//div[@class='orangehrm-bottom-container']//button[text()='"+p+"']"));
				activePage.click();
				Thread.sleep(2000);
			}
			
			//reading data from the page
			int noOfRows= driver.findElements(By.xpath("//div[@class='oxd-table-body']//div[@class='oxd-table-card']")).size();
			for(int r=1;r<=noOfRows;r++)
			{
				String id=driver.findElement(By.xpath("//div[@class='oxd-table-body']//div[@class='oxd-table-card']["+r+"]//div[@role='cell'][2]")).getText();
				String name=driver.findElement(By.xpath("//div[@class='oxd-table-body']//div[@class='oxd-table-card']["+r+"]//div[@role='cell'][3]")).getText();
				System.out.println(id+"\t"+name);
				if(id.equals("0414"))
				{	
					driver.findElement(By.xpath("//div[@class='oxd-table-body']//div[@class='oxd-table-card']["+r+"]//div[@role='cell'][9]//button[2]")).click();
					Thread.sleep(2000);
					driver.findElement(By.xpath("//button[normalize-space()='Yes, Delete'")).click();
					Thread.sleep(2000);					
				}
			}
			
		}
		
		
		
		driver.quit();
	}

}

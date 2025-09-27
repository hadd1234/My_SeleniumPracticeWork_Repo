/*
 * 1) link-> href="https://xyz.com"
 * 2) "https://xyz.com"-->Server-->Status code
 * 3) status code >=400 broken link
 * 	  statis code <=400 not broken link
 */

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BokenLinks 
{
	public static void main(String[] args) throws IOException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://www.deadlinkcity.com/");
		driver.manage().window().maximize();
		
		List<WebElement> links = driver.findElements(By.tagName("a")); // get all links
		System.out.println("Count of all links on the page is: "+links.size());
		
		int noOfBrokenLinks =0;
		
		for(WebElement linkelement:links)
		{
			String href =linkelement.getAttribute("href"); //get href attribute value for each link.
			if(href == null || href.isEmpty())
			{
				System.out.println("Link don't have href attribute..so skipping this link");
				continue;
			}
			try
			{
				URL url = new URL(href);	//convert string to url
				HttpURLConnection conn = (HttpURLConnection) url.openConnection();	//open connection ith server
				conn.connect();	//connect server and send request
				
				if(conn.getResponseCode() >= 400) //get response code and check whether it is < or > than 400
				{
					System.out.println(href+"==>This is a broken link");
					noOfBrokenLinks++;
				}
				else
				{
					System.out.println(href+"==>This is not a broken link");
				}
				
			}catch (Exception e)
			{
				//e.printStackTrace();
			}
			
		}
		System.out.println("Number of broken links on page are: "+noOfBrokenLinks);
		driver.quit();
	}

}

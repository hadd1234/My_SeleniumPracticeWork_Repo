import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyBrokenImage 
{

	public static void main(String[] args) throws InterruptedException, IOException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/broken_images");
		Thread.sleep(3000);
		
		List<WebElement> images = driver.findElements(By.tagName("img"));
		System.out.println("Total images on page"+images.size());
		for (WebElement image : images)
		{	
			String imagesrc = image.getAttribute("src");
		try {							
				URL url = new URL(imagesrc);
				HttpURLConnection httpUrlConnection = (HttpURLConnection) url.openConnection();
				httpUrlConnection.setConnectTimeout(3000);
				httpUrlConnection.connect();
				if (httpUrlConnection.getResponseCode() == 200) 
				{
					System.out.println(imagesrc + " >> " + httpUrlConnection.getResponseCode() + " >> "
							+ httpUrlConnection.getResponseMessage());
				} else
				{
					System.err.println(imagesrc + " >> " + httpUrlConnection.getResponseCode() + " >> "
							+ httpUrlConnection.getResponseMessage());
				}
				httpUrlConnection.disconnect();
			} 
		 catch (Exception e) 
		{
			System.err.println(imagesrc);
		}
		
	  }
		driver.quit();
  }
}

	

package JavaScriptExecutorDemo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollPage {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.countries-ofthe-world.com/flags-of-the-world.html");
		driver.manage().window().maximize();
		
		//1) Scroll by pixcel.
		JavascriptExecutor js =(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,3000)", "");
		System.out.println(js.executeScript("return window.pageYOffset;"));
		Thread.sleep(3000);
		
		//2) Scroll to view element.
		WebElement flag=driver.findElement(By.xpath("//img[@alt='Flag of Serbia']"));
		js.executeScript("arguments[0].scrollIntoView()", flag);
		System.out.println(js.executeScript("return window.pageYOffset"));
		Thread.sleep(3000);
		
		//3) Scroll till end
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)", "");
		System.out.println(js.executeScript("return window.pageYOffset"));
		Thread.sleep(3000);
		
		//4)Scroll at top
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)","");
		System.out.println(js.executeScript("return window.pageOfYOffset"));
	}

}

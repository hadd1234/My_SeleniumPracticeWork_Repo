package ListenersAndExtentReport;

import java.time.Duration;
import org.apache.log4j.*;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class Init 
{
	public static WebDriver driver;
	public static Logger log;
	public static WebDriverWait wait;
	
	@BeforeClass
	public void setUp() throws InterruptedException
	{
		driver = new ChromeDriver();
		wait = WebDriverWait(driver, Duration.ofSeconds(5));
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		log = LogManager.getLogger("OrangeHRM");
		Thread.sleep(3000);
	}
	private WebDriverWait WebDriverWait(WebDriver driver2, Duration ofSeconds) {
		// TODO Auto-generated method stub
		return null;
	}
	@AfterClass
	public void tearDown()
	{
		driver.quit();
	}
	
}

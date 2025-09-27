package ListenersAndExtentReport;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;

//@Listeners(ListenersAndExtentReport.MyListener.class)

public class OramgeHRM extends Init
{
	
	@Test(priority = 1)
	public void testLogo()
	{
		boolean status =driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
		Assert.assertTrue(status, "Logo is not dsplayed");
		log.info("Logo displaye corretly on dashboard");
	}
	@Test(priority = 2, retryAnalyzer =ListenersAndExtentReport.RetryAnalyzer.class )
	public void testappurl()
	{
		assertEquals(driver.getCurrentUrl(), "https://opensource-demo.orangehrmlive.com/");
		log.error("Site URL is not matching");
	}
	@Test(priority = 3, dependsOnMethods = {"testappurl"})
	public void testHomePageTitle()
	{
		assertEquals(driver.getTitle(), "OrangeHRM"); 
		log.warn("Get title test case may get skipped");
	}
	
	
}

package Utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExcelDataProvider
{
	WebDriver driver;
	String projectPath = System.getProperty("user.dir");
	ExtentReports extent;
	ExtentTest test;
	ExtentSparkReporter spark;
	
	
	@BeforeTest
	public void setUpTest() throws InterruptedException
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/login");
		Thread.sleep(4000);
		spark = new ExtentSparkReporter(projectPath + "/Online_ReportResults.html");
		extent = new ExtentReports();
		extent.attachReporter(spark);
	}
	
	@org.testng.annotations.Test(dataProvider = "test1Data")
	public void test1(String username, String password) throws InterruptedException 
	{
		
		test = extent.createTest("Login Test: " + username + " | " + password);
		
		System.out.println(username+" | "+password);
		driver.get("https://the-internet.herokuapp.com/login");
		test.info("URL is Launched");
		Thread.sleep(4000);
		
		WebElement userName = driver.findElement(By.id("username"));
		userName.sendKeys(username);
		test.info("Username is entered");
		
		WebElement userPassword = driver.findElement(By.id("password"));
		userPassword.sendKeys(password);
		test.info("Password is entered");
		
		WebElement btnLogin = driver.findElement(By.xpath("//i[@class='fa fa-2x fa-sign-in']"));
		btnLogin.click();
		test.info("Login button clicked");
		
		Thread.sleep(4000);
		
		WebElement btnLogout = driver.findElement(By.xpath("//a[@class='button secondary radius']"));
		btnLogout.click();
		test.info("Logout button clicked");
		
	}
	
	@DataProvider(name = "test1Data")
	public Object[][] getData() 
	{
		
		String excelPath = projectPath+"/Excel/data.xlsx";
		Object data[][] = testData(excelPath, "Sheet1");
		return data;
	}
	
	public static Object[][] testData(String excelPath, String SheetName) 
	{
		ExcelUtils  excel = new ExcelUtils(excelPath, SheetName);
		int rowCount = excel.getRowCount();
		int colCount = excel.getColCount();
		Object data[][]= new Object[rowCount-1][colCount];
		
		for(int i=1;i<rowCount;i++)
		{
			for(int j=0;j<colCount;j++)
			{
				String cellData = excel.getCellDataString(i, j);
				//System.out.print(cellData+" | ");
				data[i-1][j]=cellData;
			}
			System.out.println();
		}
		return data;
		
	}
	
	@AfterTest
	public void clear()
	{
		extent.flush();
		driver.quit();
		
		
	}
}

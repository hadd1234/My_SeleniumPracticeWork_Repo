package ListenersAndExtentReport;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.IRetryAnalyzer;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager extends Init implements ITestListener, IRetryAnalyzer
{
	public ExtentSparkReporter sparkReporter; //UI of report
	public ExtentReports extent; //Populate common info in report
	public ExtentTest test; //Creating test case entries in report and update statis of the test method
	public int retryCount=0;
	public int maxretryCount=2;
	public void onStart(ITestContext context)
	{
		String folderPath = System.getProperty("user.dir")+"/Reports/";
		File folder=new File(folderPath);
		if(!folder.exists())
		{
			folder.mkdirs();
		}
		String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		sparkReporter = new ExtentSparkReporter(folderPath+timestamp+"_myReport.html");
		sparkReporter.config().setDocumentTitle("Automation Report"); // Title of report
		sparkReporter.config().setReportName("Functional Report"); //name of report
		sparkReporter.config().setTheme(Theme.DARK);
		
		extent=new ExtentReports();
		extent.attachReporter(sparkReporter);
		
		extent.setSystemInfo("Conputer", "LocalHost");
		extent.setSystemInfo("Enviornment", "QA");
		extent.setSystemInfo("Tester Name", "Harshad");
		extent.setSystemInfo("OS", "Windows 11");
		extent.setSystemInfo("Browser Name", "Chrome");
	}
	 public void onTestSuccess(ITestResult result)
	 {
		 test = extent.createTest(result.getName());
		 test.log(Status.PASS, "Test Case Passed is: "+result.getName());
	 }
	 public void onTestFailure(ITestResult result)
	 {
		 test = extent.createTest(result.getName());
		 test.log(Status.FAIL, "Test Case Failed "+result.getName());
		 test.log(Status.FAIL, "Test failed caused: "+result.getThrowable());
		 TakesScreenshot ts = (TakesScreenshot)driver;
		 String failureScreenshot=ts.getScreenshotAs(OutputType.BASE64);
		 test.addScreenCaptureFromBase64String(failureScreenshot, result.getName());
	}
	 public void onTestSkipped(ITestResult result)
	 {
		 test = extent.createTest(result.getName());
		 test.log(Status.SKIP, "Test case is skipped: "+result.getName());
	 }
	 public void onFinish(ITestContext context)
	 {
		extent.flush();
	 }
	@Override
	public boolean retry(ITestResult result) 
	{
		
		if(retryCount<maxretryCount)
		{
			retryCount++;
			test=extent.createTest(result.getName());
			test.log(Status.INFO, "Retrying test->"+result.getName()+"Retry count->"+retryCount);
			return true;
		}
		return false;
	}
	

}

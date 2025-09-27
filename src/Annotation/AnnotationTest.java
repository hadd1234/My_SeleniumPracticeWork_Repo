package Annotation;

import org.testng.annotations.*;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.util.concurrent.TimeUnit;

import org.apache.poi.ss.formula.atp.Switch;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class AnnotationTest {

    WebDriver driver;
   
    // Runs once before the entire suite
    @BeforeSuite
    public void beforeSuite() {
        System.out.println("BeforeSuite: Set up global test resources (if any)");
    }
   
    // Runs once before any test <test> tag in testng.xml
    @BeforeTest
    public void beforeTest() {
        System.out.println("BeforeTest: Set up environment (e.g., browser settings, config)");
         }
    
    @Parameters("browserName")
    // Runs once before the first @Test method in the current class
    @BeforeClass
    public void beforeClass(String browserName) 
    {
        System.out.println("BeforeClass: Launching browser");        
        switch (browserName.toLowerCase()) 
        {
		case "chrome": 
				driver = new ChromeDriver();
		        driver.manage().window().maximize();
		        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		        break;
		case "edge": 
				driver = new EdgeDriver();
		        driver.manage().window().maximize();
		        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		        break;
		case "firefox": 
				driver = new FirefoxDriver();
		        driver.manage().window().maximize();
		        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		        break;
		default:
				System.out.println("Wrong browser Name");
				break;
		}
     }
    
    @Parameters("url")
    // Runs before each @Test method
    @BeforeMethod
    public void beforeMethod(String url) {
        System.out.println("BeforeMethod: Navigating to login page");
        driver.get(url );
    }
    @Test
    public void testMethod() {
        System.out.println("Test Method: Basic page load check");
        assertEquals(driver.getTitle(), "Swag Labs", "Unexpected page title");
    }
    @Parameters({"userName","password"})
    @Test
    public void testMethod2(String userName, String password) 
    {
        System.out.println("Test Method2: Login functionality check");

        driver.findElement(By.id("user-name")).sendKeys(userName);
        driver.findElement(By.id("password")).sendKeys(password);
        WebElement loginBtn = driver.findElement(By.id("login-button"));

        assertTrue(loginBtn.isDisplayed(), "Login button should be visible");
        loginBtn.click();
    }

    @Test
    public void testMethod3() {
        System.out.println("Test Method3: Add to cart verification after login");

        // Perform login
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");

        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();

        assertEquals(driver.findElement(By.className("shopping_cart_badge")).getText(), "2", "Cart item count mismatch");
    }

    // Runs after each @Test method
    @AfterMethod
    public void afterMethod() throws InterruptedException {
        System.out.println("AfterMethod: Optional cleanup after test method");
        Thread.sleep(3000);
        // Could log out here if each test logs in
    }

    // Runs once after all @Test methods in current class
    @AfterClass
    public void afterClass() {
        System.out.println("AfterClass: Quitting browser");
        if (driver != null) {
            driver.quit();
        }
    }

    // Runs after all test methods in this <test> tag (in testng.xml)
    @AfterTest
    public void afterTest() {
        System.out.println("AfterTest: Test-level cleanup");
    }

    // Runs after the entire suite
    @AfterSuite
    public void afterSuite() {
        System.out.println("AfterSuite: Final cleanup and report aggregation (if any)");
    }
}

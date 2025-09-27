import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/login");
		Thread.sleep(4000);
		
		WebElement userName = driver.findElement(By.id("username"));
		userName.sendKeys("tomsmith");
		
		WebElement userPassword = driver.findElement(By.id("password"));
		userPassword.sendKeys("SuperSecretPassword!");
		
		WebElement btnLogin = driver.findElement(By.xpath("//i[@class='fa fa-2x fa-sign-in']"));
		btnLogin.click();
		
		Thread.sleep(4000);
		
		WebElement btnLogout = driver.findElement(By.xpath("//a[@class='button secondary radius']"));
		btnLogout.click();
		
		

	}

}

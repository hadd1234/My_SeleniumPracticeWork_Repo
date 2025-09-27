package FileUpload;


import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FileUploadUsingRobotClass 
{
	public static void main(String[] args) throws AWTException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
		driver.manage().window().maximize();
		
		WebElement chooseFile = driver.findElement(By.xpath("//input[@id='filesToUpload']"));
		
		//chooseFile.click(); //If this is not working then we need to use Actions class.
		//SendKey only work in case of html has property type=File. In other case we need to use robot calss.
		
		Actions a = new Actions(driver);
		a.moveToElement(chooseFile).click().build().perform();
		Robot rb = new Robot();
		rb.delay(2000);
		
		//1) Single File upload
		
		//Ctr+c
		//Stringselction class takes string as parameter and it hold the string.
		StringSelection ss= new StringSelection("D:\\Harshad\\Interview Preparation\\Java Programs\\Find duplicate integer in array.txt");
		//Toolking.getDefaulttoolkit().getSystemClipboard this will give you system clipboard variable with type Clipbaord.
		// .setContents(Ss, nll) copy holded string into clipboard.
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
		
		//Ctr+v
		rb.keyPress(KeyEvent.VK_CONTROL);
		rb.keyPress(KeyEvent.VK_V);
		
		rb.keyRelease(KeyEvent.VK_CONTROL);
		rb.keyRelease(KeyEvent.VK_V);
				
		//Press Enter
		rb.keyPress(KeyEvent.VK_ENTER);
		rb.keyRelease(KeyEvent.VK_ENTER);
		
		
		// 2) Muiltiple file upload
		String file1= "D:\\Harshad\\Interview Preparation\\Java Programs\\Sort List.txt";
		String file2= "D:\\Harshad\\Interview Preparation\\Java Programs\\Find first non repeat char in string.txt";
		
		a.moveToElement(chooseFile).click().build().perform();
		rb.delay(2000);
		
		StringSelection ss1 = new StringSelection(file1+"\n"+file2);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss1,null);
		
		rb.keyPress(KeyEvent.VK_CONTROL);
		rb.keyPress(KeyEvent.VK_V);
		
		rb.keyRelease(KeyEvent.VK_CONTROL);
		rb.keyRelease(KeyEvent.VK_V);
		
		rb.keyPress(KeyEvent.VK_ENTER);
		rb.keyRelease(KeyEvent.VK_ENTER);
		
		
	}

}

package FileUpload;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
		driver.manage().window().maximize();
		
		
		//single file upload
		driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys("C://Users//Admin//Downloads//Sound System Recipt.docx");
		if(driver.findElement(By.xpath("//ul[@id='fileList']//li")).getText().equals("Sound System Recipt.docx"))
		{
			System.out.println("File is sucessfully uploaded");
		}
		else
		{
			System.out.println("file is not sucessfully uploaded");
		}
		
		
		//Mutiple file upload
		String file1= "D:\\Harshad\\Interview Preparation\\Java Programs\\Find duplicate integer in array.txt";
		String file2= "D:\\Harshad\\Interview Preparation\\Java Programs\\Find first non repeat char in string.txt";
		driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys(file1+"\n"+file2);
		
		//verify size
		int size= driver.findElements(By.xpath("//ul[@id='fileList']//li")).size();
		if(size==3)
		{
			System.out.println("All files are uploaded");
		}
		else
		{
			System.out.println("Files are not uploaded");
		}
		if (driver.findElement(By.xpath("//ul[@id='fileList']//li[2]")).getText().equals("Find duplicate integer in array.txt")
			    && driver.findElement(By.xpath("//ul[@id='fileList']//li[3]")).getText().equals("Find first non repeat char in string.txt")) {

			    System.out.println("Both files are present in correct order.");
			} else {
			    System.out.println("Files are not in expected order.");
			}
						
	}

}

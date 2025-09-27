package PDFReader;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import org.testng.annotations.Test;
import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.text.PDFTextStripper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import junit.framework.Assert;

public class PDFReader
{
	WebDriver driver;
	//String url="https://www.adobe.com/support/products/enterprise/knowledgecenter/media/c4611_sample_explain.pdf"; //This is browser URL	
	String url="file:///C:/Users/Admin/Downloads/c4611_sample_explain.pdf";//Download and open pdf in chrome and copy URL and use same here
	@BeforeTest
	public void setUp()
	{
		driver = new ChromeDriver();
		driver.get(url);
	}
	
	@Test
	public void readPdf() throws IOException
	{
		URL pdfURL = new URL(url);
		InputStream is= pdfURL.openStream();
		BufferedInputStream bf=new BufferedInputStream(is);
		PDDocument pdDocument = PDDocument.load(bf);
		
		//page Count
		int noOfPages = pdDocument.getNumberOfPages();
		System.out.println("Number of pages in PDF are: "+noOfPages);
		Assert.assertEquals(noOfPages, 4);
		
		//Get Entire PDF Content
		PDFTextStripper pdtext=new PDFTextStripper();
		String pdfContent=pdtext.getText(pdDocument);
		System.out.println("Entire PDF Content=====>\n"+pdfContent);
		Assert.assertTrue(pdfContent.contains("PDF BOOKMARK SAMPLE"));
		Assert.assertTrue(pdfContent.contains("Sample Bookmark File"));
		Assert.assertTrue(pdfContent.contains("Invoices"));
		
		//Get PDF Content from particular pages.
		pdtext.setStartPage(3);
		String content = pdtext.getText(pdDocument);
		System.out.println("PDF Content from page 3====> "+content);
		
		pdDocument.close();
	}
	
	@AfterTest
	public void tearDown()
	{
		driver.quit();
	}

}

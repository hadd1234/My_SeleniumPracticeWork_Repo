package ReadWriteInExcel;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteInExcel 
{
	public static void main(String[] args) throws IOException
	{
		File src=new File("C://Users//Admin//eclipse-workspace//Herokuapp//Excel//data.xlsx");
		FileInputStream fis=new FileInputStream(src);
		XSSFWorkbook xsf=new XSSFWorkbook(fis);
		XSSFSheet sheet=xsf.getSheetAt(0);
		sheet.createRow(4).createCell(0).setCellValue("Test");
		FileOutputStream fos=new FileOutputStream(src);
		xsf.write(fos);
		xsf.close();
		fis.close();
		fos.close(); 
		
		System.out.println("Value written in excel successfully");
	}

}

package ReadWriteInExcel;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcel {

	public static void main(String[] args) throws IOException 
	{
		File src=new File ("C://Users//Admin//eclipse-workspace//Herokuapp//Excel//data.xlsx");
		FileInputStream fis= new FileInputStream(src);
		XSSFWorkbook xls= new XSSFWorkbook(fis);
		XSSFSheet sheet =xls.getSheetAt(0);
		String value=sheet.getRow(1).getCell(1).getStringCellValue();
		System.out.println("Value in excel sheet is "+value);

	}

}

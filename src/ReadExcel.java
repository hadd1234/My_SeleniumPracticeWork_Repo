import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcel {

	public static void main(String[] args) throws IOException 
	{
		File file = new File("C://Users//Admin//eclipse-workspace//Herokuapp//Excel//data.xlsx");	//Provide path of file
		FileInputStream fis = new FileInputStream(file);	//Open file in read mode
		XSSFWorkbook xsf = new XSSFWorkbook(fis);	//Create excel workbbok meomery
		XSSFSheet sheet = xsf.getSheetAt(0);	//Get excel sheet
		String cellValue = sheet.getRow(1).getCell(0).getStringCellValue();	//povide row and column to get the value
		System.out.println(cellValue);//Print the value
		xsf.close();//close the file

	}

}

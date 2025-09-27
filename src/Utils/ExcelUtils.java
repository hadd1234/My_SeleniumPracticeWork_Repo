package Utils;

import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils 
{
	static String projectPath;
	static XSSFWorkbook workbook;
	static XSSFSheet sheet;
	
	public ExcelUtils(String exclPath, String sheetName)
	{		
		try 
		{			
			workbook = new XSSFWorkbook(exclPath);
			sheet = workbook.getSheet(sheetName);
		} catch (IOException e) 
		{
			System.out.println(e.getMessage());
			System.out.println(e.getCause());
			e.printStackTrace();
		}
		
	}
	
	public static int getRowCount() 
	{
		int rowCount=0;
		try 
		{
			rowCount = sheet.getPhysicalNumberOfRows();
			System.out.println("No of Rows: "+rowCount);
		} catch (Exception e) 
		{	
			System.out.println(e.getMessage());
			System.out.println(e.getCause());
			e.printStackTrace();
		}
		return rowCount;
	}
	public static int getColCount() 
	{
		int ColCount=0;
		try 
		{
			ColCount = sheet.getRow(0).getPhysicalNumberOfCells();
			System.out.println("No of Columns: "+ColCount);
		} catch (Exception e) 
		{	
			System.out.println(e.getMessage());
			System.out.println(e.getCause());
			e.printStackTrace();
		}
		return ColCount;
	}
	public static String getCellDataString(int rowNum, int colNum)
	{
		String cellData = null;
		try 
		{
			cellData = sheet.getRow(rowNum).getCell(colNum).getStringCellValue();
		//	System.out.println(cellData);
		} catch (Exception e) 
		{	
			System.out.println(e.getMessage());
			System.out.println(e.getCause());
			e.printStackTrace();
		}
		return cellData;
	}

		public static void getCellDataNumaric(int rowNum, int colNum)
		{
			
			try 
			{
				double cellData = sheet.getRow(rowNum).getCell(colNum).getNumericCellValue();
			//	System.out.println(cellData);
			} catch (Exception e) 
			{	
				System.out.println(e.getMessage());
				System.out.println(e.getCause());
				e.printStackTrace();
			}
	}


}

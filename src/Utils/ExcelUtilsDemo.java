package Utils;

public class ExcelUtilsDemo 
{
	public static void main(String[] args)
	{
		String projectPath = System.getProperty("user.dir");
		ExcelUtils excel = new ExcelUtils(projectPath+"/Excel/data.xlsx", "Sheet1");
		excel.getRowCount();
		excel.getCellDataString(0, 0);
		excel.getCellDataNumaric(1, 1);
		
	}

}

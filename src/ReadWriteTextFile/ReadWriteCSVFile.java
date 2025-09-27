package ReadWriteTextFile;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;

public class ReadWriteCSVFile 
{
	public static void main(String[] args) throws IOException 
	{
		PrintWriter pw=new PrintWriter("Output.csv");
		pw.write(10+",");
		pw.write(11+",");
		pw.write(12+",");
		pw.close();
		System.out.println("CSV written Successfully.");
		
		FileReader reader=new FileReader("Output.csv");
		BufferedReader br= new BufferedReader(reader);
		String line;
		while((line=br.readLine())!=null)
		{
			System.out.println(line);
		}
		System.out.println("CSV read successfully.");
		br.close();

	}

}

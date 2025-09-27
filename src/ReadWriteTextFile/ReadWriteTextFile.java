package ReadWriteTextFile;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ReadWriteTextFile
{

	public static void main(String[] args) throws IOException 
	{
		FileWriter fw=new FileWriter("OutputFile.txt");
		BufferedWriter writer=new BufferedWriter(fw);
		writer.write("My Name is Harshad");
		writer.newLine();
		writer.write("I Stay in Bavdhan");
		writer.close();
		System.out.println("Text File writtern successfully");
		
		FileReader fr = new FileReader("OutputFile.txt");
		BufferedReader reader = new BufferedReader(fr);
		String line;
		while((line=reader.readLine())!=null)
		{
			System.out.println(line);
		}
		System.out.println("File read successfully.");
		reader.close();
	}

}

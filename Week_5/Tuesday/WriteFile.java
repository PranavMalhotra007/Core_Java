import java.io.*;
class WriteFile
{
	public static void main(String[]args) throws IOException
	{
		File f = new File("D:/Training/Week_5/Tuesday/File/Pranav.txt");
		FileWriter f1 = new FileWriter(f);
		f1.write("Hello Pranav, Knowledge Cancels Fear");
		f1.close();
		System.out.println("Success");
	}
}
import java.io.*;
class CreateFile
{
	public static void main(String[]args) throws IOException
	{
		File f = new File("D:/Training/Week_5/Tuesday/File/Pranav.txt");
		if(f.createNewFile())
		{
			System.out.println("File Created Susccesfully");
		}
		else
		{
			System.out.println("File Not Created Error");
		}
	}
}
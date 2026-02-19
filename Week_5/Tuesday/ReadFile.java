import java.io.*;
import java.util.Scanner;
class ReadFile
{
	public static void main(String[]args) throws IOException
	{
		File f = new File("D:/Training/Week_5/Tuesday/File/Pranav.txt");
		//FileReader f1 = new FileReader(f);
		Scanner sc = new Scanner(f);
		while(sc.hasNextLine())
		{
			System.out.println(sc.nextLine());
		}

		/*int ch;
        	while ((ch = f1.read()) != -1)
        	{
            		System.out.print((char) ch);
        	}*/
		sc.close();
		//f1.close();
	}
}
import java.util.Scanner;
import java.io.*;
public class TypeWriter
{
	public static void main(String[]args) throws IOException
	{
		Scanner sc = new Scanner(System.in);
		File f = new File("D:/Training/Week_5/File/typeWriter.txt");
		if(f.createNewFile())
		{
			System.out.println("File Created Successfully");
		}
		else
		{
			System.out.println("File Already Created");
		}
		System.out.println("Press 1 to type \nPress 2 to Read \nPress 0 to exit");
		int option = sc.nextInt();
		sc.nextLine();
		while(option!=0)
		{
			if(option == 1)
			{
				FileWriter w1 = new FileWriter(f);
				System.out.println("Type text (type 'exit' to stop):");
                		while (true)
                		{
                    			String line = sc.nextLine();
                    			if(line.equalsIgnoreCase("exit"))
                        		break;
               				w1.write(line + "\n");
                		}
				w1.close();
			}
			else if(option == 2)
			{
				Scanner s1 = new Scanner(f);
				while(s1.hasNextLine())
				{
					System.out.println(s1.nextLine());
				}
				s1.close();
			}
			System.out.println("Choose Again: ");
			option = sc.nextInt();
			sc.nextLine();
		}
		sc.close();		
	}
}

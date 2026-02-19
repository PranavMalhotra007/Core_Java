import java.util.Scanner;
public class Check_Char
{
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Character :- ");
		char c = sc.next().charAt(0);

		if(c>=65 && c<=90)
			System.out.println("Character is in Upper Case");
		else
			System.out.println("Character is Not in Upper Case");
		
		sc.close();
		/*int x = 12;
		x=x++;
		x=x++;
		x=x++;
		x=++x;
		x=x++;
		System.out.println(x)*/;
	}
}
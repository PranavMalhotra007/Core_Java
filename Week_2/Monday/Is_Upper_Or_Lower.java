import java.util.Scanner;
class Is_Upper_Or_Lower
{
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Character");
		char c = sc.next().charAt(0);		
		if(c>=65&&c<=90)
			System.out.println("It is in Upper Case");
		else if(c>='a'&&c<='z')
			System.out.println("It is in Lower Case");
		else
			System.out.println("It is not an Alphabet");
		sc.close();
	}
}
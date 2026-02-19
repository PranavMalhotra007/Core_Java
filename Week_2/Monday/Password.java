import java.util.Scanner;
public class Password
{
public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		String password = "Hello123";
		System.out.println("Enter Password");
		int i=0;
		while(i<3)
		{	
			String input = sc.next();
			if(password.equals(input))
			{
				System.out.println("Login Sucessfully!!!");
				break;
			}
			System.out.println("Try Again");
			i++;
		}
		if(i==3)
			System.out.println("Wrong Password Account Blocked!!!!");
		System.out.println("Program Ended");
		sc.close();
	}
}
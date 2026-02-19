import java.util.Scanner;
public class Divisble5_11
{
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number :- ");
		int n = sc.nextInt();

		//int n = Integer.parseInt(args[0]);
		if(n%55==0)
			System.out.println("Number is Divisible By Both 5 and 11");
		else
		{
			if(n%5==0)
				System.out.println("Number is Divisble by 5 But Not 11");
			else if(n%11==0)
				System.out.println("Number is Divisble by 11 But Not 5");
			else
				System.out.println("Number is Not Divisible by Both 5 and 11");
		}
		
		sc.close();
	}
}
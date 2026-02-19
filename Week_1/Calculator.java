import java.util.Scanner;
public class Calculator
{
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);	
		System.out.println("Calculator Menu:- \n1. Addition \n2. Subtraction \n3. For Multiplication \n4. Division \n5. Modulas");
		System.out.println();
		System.out.println("Enter the option:- ");
		int n = sc.nextInt();
		System.out.println("Enter the First No:- ");
		int a = sc.nextInt();
		System.out.println("Enter the Second No:- ");
		int b = sc.nextInt();
		switch(n)
		{
		case 1:
			System.out.println("You Have Chosen Addition");
			System.out.println("Ans is "+(a+b));
			break;
		case 2:
			System.out.println("You Have Chosen Subtraction");
			System.out.println("Ans is "+(a-b));
			break;
		case 3:
			System.out.println("You Have Chosen Multiplication");
			System.out.println("Ans is "+(a*b));
			break;
		case 4:
			System.out.println("You Have Chosen Division");
			if(b==0)
			{
				System.out.println("Cannot Divide By Zero");
				break;
			}
			System.out.println("Ans is "+(double)(a/b));
			break;
		case 5:
			System.out.println("You Have Chosen Modulas");
			System.out.println("Ans is "+(a%b));
			break;

		default:
			System.out.println("Check Your Eyes First and Then Do Calculation");
		}
		sc.close();
	}
}	



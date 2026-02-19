import java.util.Scanner;
class Square_Check
{
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Length:-");
		int length = sc.nextInt();
		System.out.println("Enter Breath:-");
		int breath = sc.nextInt();
		if(length==breath)
		{
			System.out.println("It is a Square");
		}
		else
		{
			System.out.println("It is not a Square , it is a rectangle");
		}
		sc.close();
	}
}
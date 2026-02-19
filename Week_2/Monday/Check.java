import java.util.Scanner;
class Check
{
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the age:-");
		int age = sc.nextInt();
		if(age>=20)
		{
			System.out.println("He can Drive Car");
		}
		else if(age>=18 && age<20)
		{
			System.out.println("He can Drive Bike");
		}
			else if(age>=16 && age<18)
		{
			System.out.println("He can Drive Scooty");
		}
			else
		{
			System.out.println("He can not Drive ");
		}
		sc.close();
	}
}
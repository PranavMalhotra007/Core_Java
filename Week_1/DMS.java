import java.util.Scanner;
public class DMS
{
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		// simple if
		// if else
		// if else if/else if ladder
		// nested if
		// switch
		/*
		System.out.println("----------------Simple if-----------------");
		int age = 18;
		if(age>=18)
		{
			System.out.println("You can vote");
		}
		System.out.println("You can't vote");
		System.out.println("----------------if else-------------------");
		int age = 16;
		if(age>=18)
			System.out.println("You can vote");
		else
			System.out.println("You can't vote");
		

		System.out.println("---------------if else if-----------------");
		System.out.println("Enter the Marks :- ");
		int marks = sc.nextInt();
		if(marks>=60 && marks<=100)
			System.out.println("First Division");
		else if(marks>=45 && marks<60)
			System.out.println("Second Division");
		else if(marks>=33 && marks<45)
			System.out.println("Third Division");
		else if(marks<33)
			System.out.println("Fail");
		else
			System.out.println("Enter Valid Marks");
		System.out.println("-------------Nested if else---------------");
		System.out.println("Enter the Age :- ");
		int age = sc.nextInt();
		System.out.println("Enter the Weight :- ");
		int weight = sc.nextInt();
		System.out.println("Enter the blood count :- ");
		int blood = sc.nextInt();
		if(age>=18)
		{
			if(weight>45)
			{
				if(blood>9)
					System.out.println("You can Donate Blood");
				else
					System.out.println("You Need Donation , Drink Juice More");
			}
			else
				System.out.println("You Need To Eat and Grow Healthy First");
		}
		else
			System.out.println("Wait Till You are 18!");
		*/
		System.out.println("---------------Switch Case---------------");
		System.out.println("Enter the Number Between 1 to 4 :- ");
		int n = sc.nextInt();
		switch(n)
		{
		case 1:
			System.out.println("You Entered 1");
			break;
		case 2:
			System.out.println("You Entered 2");
			break;
		case 3:
			System.out.println("You Entered 3");
			break;
		case 4:
			System.out.println("You Entered 4");
			break;
		default:
			System.out.println("Enter Number Between 1 to 4!!!!");
		}
		sc.close();
	}
}	



















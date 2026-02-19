import java.util.Scanner;
class Grade
{
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the marks:-");
		int marks = sc.nextInt();
		if(marks>=90)
			System.out.println("The Grade is A+");
		else if(marks>=80 && marks<90)
			System.out.println("The Grade is A");
		else if(marks>=70 && marks<80)
			System.out.println("The Grade is B+");
		else if(marks>=60 && marks<70)
			System.out.println("The Grade is B");
		else if(marks>=50 && marks<60)
			System.out.println("The Grade is C+");
		else if(marks>=40 && marks<50)
			System.out.println("The Grade is C");
		else
			System.out.println("The Person did not Pass");
		sc.close();
	}
}
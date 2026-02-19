import java.util.Scanner;
class Attendance
{
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter No. of classes Held");
		int held = sc.nextInt();
		System.out.println("Enter No. of classes Attended");
		int attended = sc.nextInt();
		double per = (double)(attended*100)/held;
		System.out.println("Your Attendace is "+per);
		if(per>=75)
		{
			System.out.println("You are eligible for Exam");
		}
		else
			System.out.println("You are not eligible for Exam");
		sc.close();
	}
}
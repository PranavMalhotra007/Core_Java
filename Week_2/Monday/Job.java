import java.util.Scanner;
class Job
{
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Age:-");
		int age = sc.nextInt();
		System.out.println("Enter Sex:-");
		char s = Character.toUpperCase(sc.next().charAt(0));
		System.out.println("Enter Marital Status:-");
		char ms = Character.toUpperCase(sc.next().charAt(0));
		if(s=='F')
			System.out.println("You are eligible to work in Urban Areas");
		else if(s=='M' &&(age>=20 && age<40))
			System.out.println("You are eligible to work anywhere");
		else if(s=='M' &&(age>=40 && age<=60))
			System.out.println("You are eligible to work in Urban Areas");
		else
			System.out.println("ERROR");
		sc.close();
	}
}
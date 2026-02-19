import java.util.Scanner;
class Oldest_And_Youngest
{
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 1st Person Age:-");
		int a = sc.nextInt();
		System.out.println("Enter 2nd Person Age:-");
		int b = sc.nextInt();
		System.out.println("Enter 3rd Person Age:-");
		int c = sc.nextInt();
		String old = (a>b)?(a>c)?"1st Person is Oldest":"2nd Person is Oldest":(b>c)?"2nd Person is Oldest":"3rd Person is Oldest";
		String young = (a<b)?(a<c)?"1st Person is Youngest":"3rd Person is Youngest":(b<c)?"2nd Person is Youngest":"3rd Person is Youngest";
		System.out.println(old);
		System.out.println(young);
		sc.close();
	}
}
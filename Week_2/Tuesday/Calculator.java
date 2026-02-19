import java.util.Scanner;
class Calculator
{
public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Menu : \n1. Addition\n2. Subtraction\n3. Product\n4. Division\n5. Remainder\n6. Discount");
		int option = sc.nextInt();
		switch(option)
		{
			case 1:{
				System.out.println("Enter First Value:-");
				int a = sc.nextInt();
				System.out.println("Enter Second Value:-");
				int b = sc.nextInt();
				add(a,b);
				break;}
			case 2:{
				System.out.println("Enter First Value:-");
				int a = sc.nextInt();
				System.out.println("Enter Second Value:-");
				int b = sc.nextInt();
				sub(a,b);
				break;}
			case 3:{
				System.out.println("Enter First Value:-");
				int a = sc.nextInt();
				System.out.println("Enter Second Value:-");
				int b = sc.nextInt();
				pro(a,b);
				break;}
			case 4:{
				System.out.println("Enter First Value:-");
				double a = sc.nextDouble();
				System.out.println("Enter Second Value:-");
				double b = sc.nextDouble();
				div(a,b);
				break;}
			case 5:{
				System.out.println("Enter First Value:-");
				int a = sc.nextInt();
				System.out.println("Enter Second Value:-");
				int b = sc.nextInt();
				remainder(a,b);
				break;}
			case 6:{
				System.out.println("Enter Amount Value:-");
				double a = sc.nextDouble();
				System.out.println("Enter Discount Value:-");
				double b = sc.nextDouble();
				discount(a,b);
				break;}
			default:{
				System.out.println("Enter Correct Value!!!!!");}
		}
		sc.close();
	}

	public static void add(int a, int b)
	{
		System.out.println("Answer after Addition is "+(a+b));
	}
	public static void sub(int a, int b)
	{
		System.out.println("Answer after Subtraction is "+(a-b));
	}
	public static void pro(int a, int b)
	{
		System.out.println("Answer after Product is "+(a*b));
	}
	public static void div(double a, double b)
	{
		System.out.println("Answer after Division is "+(a/b));
	}
	public static void remainder(int a, int b)
	{
		System.out.println("Answer after Remainder is "+(a%b));
	}
	public static void discount(double a, double b)
	{
		System.out.println("Answer after Discount is "+((a*(100-b))/100));
	}

}







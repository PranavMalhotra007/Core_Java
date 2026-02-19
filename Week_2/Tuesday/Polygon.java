import java.util.Scanner;
class Polygon
{
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Menu : \n1. Area of Rectangle\n2. Area of Square\n3. Area of Circle\n4. Area of Triangle");
		int option = sc.nextInt();
		switch(option)
		{
			case 1:
			{
				System.out.println("Enter Length Value:-");
				int a = sc.nextInt();
				System.out.println("Enter Breadth Value:-");
				int b = sc.nextInt();
				rectangle(a,b);
				break;
			}
			case 2:
			{
				System.out.println("Enter Side Length Value:-");
				int a = sc.nextInt();				
				square(a);
				break;
			}
			case 3:
			{
				System.out.println("Enter Radius Value:-");
				double a = sc.nextDouble();
				circle(a);
				break;
			}
			case 4:
			{
				System.out.println("Enter Base Value:-");
				int a = sc.nextInt();
				System.out.println("Enter Height Value:-");
				int b = sc.nextInt();
				triangle(a,b);
				break;
			}
			default:{
				System.out.println("Enter Correct Value!!!!!");}
		}
		sc.close();
	}
	public static void rectangle(int a,int b)
	{
		System.out.println("Area of Rectangle is "+(a*b));
	}
	public static void square(int a)
	{
		System.out.println("Area of Square is "+(a*a));
	}
	public static void circle(double a)
	{
		System.out.println("Area of Circle is "+(a*a*3.14));
	}
	public static void triangle(int a,int b)
	{
		System.out.println("Area of Triangle is "+((a*b)/2));
	}


}
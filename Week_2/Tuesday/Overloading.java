public class Overloading
{
public static void main(String[]args)
	{
		demo((byte)10);
	}
	public static void demo(byte a)
	{
		System.out.println("Byte Method is Called");
	}
	public static void demo(short a)
	{
		System.out.println("Short Method is Called");
	}
	public static void demo(int a)
	{
		System.out.println("Int Method is Called");
	}
	public static void demo(long a)
	{
		System.out.println("Long Method is Called");
	}
	public static void demo(float a)
	{
		System.out.println("Float Method is Called");
	}
	public static void demo(double a)
	{
		System.out.println("Double Method is Called");
	}
	public static void demo(boolean a)
	{
		System.out.println("Boolean Method is Called");	
	}
}
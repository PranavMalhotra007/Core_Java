public class Typecasting
{
	public static void main(String[]args)
	{
		System.out.println("--------------widening-------------");
		byte b = 100;
		int i = b;
		System.out.println(b);
		System.out.println(i);
		long l = 2000;
		float f = l;
		System.out.println(l);
		System.out.println(f);
		System.out.println("-------------Narrowing------------");
		int i2 = 20000;
		byte b2 = (byte)i2;
		short s = (short)i2;
		System.out.println(i2);
		System.out.println(b2);
		System.out.println(s);
	}
}


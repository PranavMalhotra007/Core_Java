abstract class Parent
{
	public Parent()
	{
		System.out.println("Constructor");
	}
	static
	{
		System.out.println("Static initializer");
	}
	{
		System.out.println("Non-staitc initializer");
	}

	public abstract void abs();
}
class Child extends Parent
{
	public void abs()
	{
		System.out.println("Abstract method body");
	}
	public Child()
	{	
		System.out.println("Child Constructor");
	}
}
public class Abstraction
{
	public static void main(String[]args)
	{
		Child c1 = new Child();
		c1.abs();
		Parent p1 = new Child();
		p1.abs();
	}
}
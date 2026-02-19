class Laptop
{
	private int price = 10000;
	public int getPrice()
	{
		return price;
	}
	public void setPrice(int price)
	{
		this.price = price;
		System.out.println("this = "+this);
	}
}
public class Laptop_Driver
{
	public static void main(String[] args)
	{
		Laptop l = new Laptop();
		System.out.println(l);
		System.out.println(l.getPrice());
		l.setPrice(20000);
		System.out.println(l.getPrice());
	}
}




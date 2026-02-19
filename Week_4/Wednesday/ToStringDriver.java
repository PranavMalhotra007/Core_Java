class ToString
{
	int number;
	String name;
	int roll;
	String college;
	public ToString(int number , String name , int roll , String college)
	{
		this.number = number;
		this.name = name;
		this.roll = roll;
		this.college = college;
	}
	@Override
	public String toString()
	{
		return "Object = "+number+" "+name+" "+roll+" "+college; 
	}
}
public class ToStringDriver
{
	public static void main(String[]args)
	{
		ToString t1 = new ToString(1,"Tanmay",29,"LPU");
		System.out.println(t1);
	}
}
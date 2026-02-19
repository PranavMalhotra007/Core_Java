interface Father
{
	void Bike();
}
interface Mother
{
	void Bike();
}
class Daughter implements Father, Mother
{
	public void Bike()
	{
		System.out.println("Child Old Bike");
	}
}
	


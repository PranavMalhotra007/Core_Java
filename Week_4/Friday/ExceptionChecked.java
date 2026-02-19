public class ExceptionChecked
{
	public static void main(String[]args)
	{		
		System.out.println("----------Software open----------");
		for(int i = 1;i<=15;i++)
		{
			try
			{
				Thread.sleep(1000);
			}
			catch(InterruptedException e)
			{
				e.printStackTrace();
			}
			System.out.println(i);
		}		
		System.out.println("----------Software closed----------");
	}
}
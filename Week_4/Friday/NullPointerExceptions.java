public class NullPointerExceptions
{
	public static void main(String[]args)
	{		
		System.out.println("----------Software open----------");
		String s1 = "Naman";
		try
		{
			s1 = null;
			System.out.println(s1.length());
		}
		catch(NullPointerException tr)
		{
			System.out.println("Exception Handled");
			System.out.println(tr.getMessage());
		}	
		System.out.println("----------Software closed----------");
	}
}
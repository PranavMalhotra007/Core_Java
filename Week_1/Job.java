/* if your Knowledge == java
stream it
Degree Btech 
then you can get job in java
*/
import java.util.Scanner;
public class Job
{
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Degree :- ");
		String degree = sc.next().toLowerCase();
		if(degree.equals("btech"))
		{
			System.out.println("Enter Stream :- ");
			String stream = sc.next().toLowerCase();
			if(stream.equals("it"))
			{
				System.out.println("Enter Knowledge :- ");
				String knowlegde = sc.next().toLowerCase();
				if(knowlegde.equals("java"))
					System.out.println("You Can Get The Job");
				else
					System.out.println("You Can Not Get The Job As Your Knowlege isn't Java");
			}
			else
				System.out.println("You Can Not Get The Job As Your Stream isn't IT");
		}
		else
			System.out.println("You Can Not Get The Job As Your Degree Isn't B. Tech.");

		sc.close();
	}
}
		
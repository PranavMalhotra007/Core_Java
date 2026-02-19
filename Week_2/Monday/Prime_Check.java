import java.util.Scanner;
public class Prime_Check
{
public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Number:-");
		boolean flag = true;
		int n = sc.nextInt();
  		if(n==1)
		{
			System.out.println("The Number is not a Prime Number");
			flag = false;
		}
		for(int i=2;i*i<n;i++)
		{
			if(n%i==0)	
			{
				System.out.println("The Number is Not a Prime Number");
				flag = false;
				break;
			}
		}
		if(flag)
			System.out.println("It is a Prime Number");
		
		sc.close();
	}
}
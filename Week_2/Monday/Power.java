import java.util.Scanner;
public class Power{
public static void main(String[]args){
	Scanner sc = new Scanner(System.in);
	char c = 'Y';
	do
	{
		//double ans = 1;
		int ans = 1;
		System.out.println("Enter A:-");
		int a = sc.nextInt();
		System.out.println("Enter B:-");
		int b = sc.nextInt();
		for(int i=0;i<b;i++)
		{
			ans=ans*a;
		}
		//ans = Math.pow(a,b);
		System.out.println("Answer is "+ans);
		System.out.println("Do you Want To Continue y/Y Or Press Any Other Key to Stop");
		c=Character.toUpperCase(sc.next().charAt(0));
	}while(c=='Y');
	System.out.println("Program Ended");
	sc.close();
	}
}
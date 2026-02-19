import java.util.Scanner;
public class Sum{
public static void main(String[]args){
	Scanner sc = new Scanner(System.in);
	int ans=0;
	System.out.println("Enter the Number:-");
	int n = sc.nextInt(); 
	while(n>0)
	{	
		ans+=n;
		System.out.println("Enter the Number:-");
		n = sc.nextInt();	
	}	
	System.out.println("Program Ended");
	System.out.println("Sum is "+ans);
	sc.close();
	}
}
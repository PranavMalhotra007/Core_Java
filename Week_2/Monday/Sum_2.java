import java.util.Scanner;
public class Sum_2{
public static void main(String[]args){
	Scanner sc = new Scanner(System.in);
	int ans=0;
	//System.out.println("Enter the Number:-");
	//int n = sc.nextInt(); 
	//ans+=n;
	int count=0;
	do
	{
		count++;	
		System.out.println("Enter the Number:-");
		int n = sc.nextInt();
		ans+=n;	
		
	}while(ans<=100);
	System.out.println("Program Ended");
	System.out.println("Sum is "+ans);
	System.out.println("Count is "+count);
	sc.close();
	}
}
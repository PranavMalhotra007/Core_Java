import java.util.Scanner;
public class Factorial{
public static void main(String[]args){
	Scanner sc = new Scanner(System.in);
	long i=1;
	long fact=1;
	char c = 'Y';
	do
	{
		System.out.println("Current Factorial is "+(fact*=i));
		i++;
		System.out.println("Do you Want To Continue y/Y Or Press Any Other Key to Stop");
		c=Character.toUpperCase(sc.next().charAt(0));
	}while(c=='Y');
	System.out.println("Last Factorial was "+fact);
	sc.close();
	}
}
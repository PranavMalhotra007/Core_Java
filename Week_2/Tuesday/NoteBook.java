import java.util.Scanner;
class NoteBook
{
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number of Pages is in Notebook :-");
		int a = sc.nextInt();
		System.out.println("Enter Price of Notebook:-");
		int b = sc.nextInt();
		display(a,b);
		sc.close();
	}
	public static void display(int a,int b)
	{
		System.out.println("****************************************");
		System.out.println("Number of Pages :- "+a);
		System.out.println("Price of Notebook :- "+b);
		System.out.println("****************************************");
	}
}
	
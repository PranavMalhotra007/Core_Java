import java.util.Scanner;
class Books
{
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Menu : \n1. Murder On The Orient Express\n2. The Catacomb\n3. Percy Jackson: The Lightning Thief\n4. And Then There Were None\n5. Harry Potter Book 3");
		int option = sc.nextInt();
		switch(option)
		{
			case 1:
			{			
				display("Murder On the Orient Express",4,343,"Agatha Christie",399.0);
				break;
			}
			case 2:
			{			
				display("The Catacomb",5,328,"Madeleine Roux",349.0);
				break;
			}
			case 3:
			{			
				display("Percy Jackson: The Lightning Thief",5,405,"Rick Rioden",249.0);
				break;
			}
			case 4:
			{				
				display("And Then There were None",3,443,"Agatha Christie",299.0);
				break;
			}
			case 5:
			{				
				display("Harry Potter Book 3",4,300,"J. K. Rowling",499.0);
				break;
			}
			default:{
				System.out.println("Enter Correct Value!!!!!");}
		}
		sc.close();
	}
	public static void display(String name,int rating,int no_pages,String author,double price)
	{
		System.out.println("****************************************");
		System.out.println("Book Title :- "+name);
		System.out.println("Rating :- "+rating+" Stars");
		System.out.println("Number of Pages :- "+no_pages);
		System.out.println("Author :- "+author);
		System.out.println("Price of Book :- "+price);
		System.out.println("****************************************");
	}

}
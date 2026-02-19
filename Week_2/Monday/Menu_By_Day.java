import java.util.Scanner;
class Menu_By_Day
{
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the day:-");
		String day = sc.next().toLowerCase();
		switch(day)
		{
			case "monday":
				System.out.println("Eat Briyani");
				break;
			case "tuesday":
				System.out.println("Eat Burger");
				break;
			case "wednesday":
				System.out.println("Eat Samosa");
				break;
			case "thursday":
				System.out.println("Eat Pizza");
				break;
			case "friday":
				System.out.println("Eat Momo");
				break;
			case "saturday":
				System.out.println("Eat Bread Pakoda");
				break;
			case "sunday":
				System.out.println("Eat Chowmin");
				break;
			default:
				System.out.println("Enter a valid day of Week");
		}
		sc.close();
	}
}


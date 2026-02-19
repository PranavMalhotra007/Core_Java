import java.util.*;
class Greater
{
public static void main(String[]args)
{

Scanner sc = new Scanner(System.in);

// For Two Numbers

/*System.out.println("Enter the First Number:-");
int a = sc.nextInt();
System.out.println("Enter the Second Number:-");
int b = sc.nextInt();

String ans = (a>b)?"First Is Greatest":"Second Is Greatest";
System.out.println(ans); */

// For Three Numbers

System.out.println("Enter the First Number:-");
int a = sc.nextInt();
System.out.println("Enter the Second Number:-");
int b = sc.nextInt();
System.out.println("Enter the Third Number:-");
int c = sc.nextInt();


String ans = (a>b)?(a>c)?"First Is Greatest":"Third Is Greatest":(b>c)?"Second Is Greatest":"Third Is Greatest";
System.out.println(ans);


}
}

import java.util.*;
class Rich
{
public static void main(String[]args)
{

Scanner sc = new Scanner(System.in);
System.out.println("Enter the Amount :- ");
Long amount = sc.nextLong();
String ans = (amount>100000l)?"You are Rich":"You are not Rich";
System.out.println(ans);

}
}

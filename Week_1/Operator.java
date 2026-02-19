class Operator
{
public static void main(String[]args)
{

//Arithmetic Operator

int a = 10;
int b = 2;
System.out.println("a = "+a+" b = "+b);
System.out.println("--------------Arithmetic Operator--------------");
System.out.println(a+b);
System.out.println(a-b);
System.out.println(a*b);
System.out.println(a/b);
System.out.println(a%b);

//Relational Operator

System.out.println("--------------Relational Operator--------------");
System.out.println(a>b);
System.out.println(a<b);
System.out.println(a==b);
System.out.println(a>=b);
System.out.println(a<=b);
System.out.println(a!=b);

//Logical Operator

String brand = "Zara";
int price = 4999;
char size = 'M';
String color = "Red";

System.out.println("--------------Logical Operator--------------");
boolean res  = (brand=="Zara" && price<=5000 && size =='M' && color =="Blood Red");
System.out.println(res);
res  = (brand=="Zara" || price<=5000 || size =='M' || color =="Blood Red");
System.out.println(res);

System.out.println("--------------Conditional Operator--------------");

//boolean res = (condition)? statement_1 : statement_2;
// if true res will be statement_1;
// if flase res will be statement_2;


int age = 17;
System.out.println("Age = "+age);
System.out.println("Is age Greater than 17 ?");
boolean ans = (age>17)?true:false;
System.out.println(ans);

//("--------------Assignment Operator--------------");
//int b = 100;

System.out.println("--------------Compound Assignment Operator--------------");

int bal = 500;
bal = bal+500;
System.out.println(bal);


}
}
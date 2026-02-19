import java.util.Scanner;

public class Exceptions {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("----------Software open----------");

        System.out.println("Enter the First Number:");
        int a = sc.nextInt();

        System.out.println("Enter the Second Number:");
        int b = sc.nextInt();

        try {
            int c = a / b;

            String name = "Naman";
            name = null;

            System.out.println(c);
            System.out.println(name);
            System.out.println(name.charAt(5));

            int[] arr = new int[0];
            arr[2] = 10;
        }
        catch (ArithmeticException tr) {
            System.out.println("Arithmetic Exception Handled");
        }
        catch (NullPointerException tr) {
            System.out.println("Null Pointer Exception Handled");
        }
        catch (StringIndexOutOfBoundsException tr) {
            System.out.println("String Index Out Of Bounds Exception Handled");
        }
        catch (ArrayIndexOutOfBoundsException tr) {
            System.out.println("Array Index Out Of Bounds Exception Handled");
        }
        catch (Exception tr) {
            System.out.println("General Exception Handled");
        }

        sc.close();
        System.out.println("----------Software closed----------");
    }
}

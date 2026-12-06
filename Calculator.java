
import java.util.Scanner;

class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Addition = " + (a+b));
        System.out.println("Subtraction = " + (a-b));
        System.out.println("Multiplication = " + (a*b));
        System.out.println("Modulus = "+(a%b));

        if (b != 0)
            System.out.println("Error: Cannot divide by zero");
        else
            System.out.println("Cannot divide by zero");

        sc.close();
    }
}

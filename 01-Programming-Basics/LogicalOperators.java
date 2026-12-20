
import java.util.Scanner;

public class LogicalOperators {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.println("Both numbers greater than 10: " + (a > 10 && b > 10));

        System.out.println("At least one number greater than 10: " + (a > 10 || b > 10));

        System.out.println("First number NOT greater than 10: " + !(a > 10));

        sc.close();
    }
}

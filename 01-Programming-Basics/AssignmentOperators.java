
import java.util.Scanner;

public class AssignmentOperators {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int a = sc.nextInt();

        System.out.println("Initial value: " + a);

        a += 5;
        System.out.println("After += 5: " + a);

        a -= 3;
        System.out.println("After -= 3: " + a);

        a *= 2;
        System.out.println("After *= 2: " + a);

        a /= 4;
        System.out.println("After /= 4: " + a);

        a %= 5;
        System.out.println("After %= 5: " + a);

        sc.close();
    }
}

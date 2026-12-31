import java.util.Scanner;

public class SumOfDigitsFor {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int sum = 0;

        for (int i = n; i > 0; i = i / 10) {

            int digit = i % 10;

            sum = sum + digit;
        }

        System.out.println("Sum of digits: " + sum);

        sc.close();
    }
}

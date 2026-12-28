import java.util.Scanner;

public class SquareNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int square = number * number;

        System.out.println("Square: " + square);

        sc.close();
    }
}
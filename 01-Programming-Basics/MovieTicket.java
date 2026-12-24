import java.util.Scanner;

public class MovieTicket {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        double ticketPrice = 200;
        double finalPrice;

        if (age < 0) {
            System.out.println("Invalid Age");
        }
        else if (age < 5) {
            finalPrice = 0;
            System.out.println("Ticket Price: Rs." + finalPrice);
        }
        else if (age <= 12) {
            finalPrice = ticketPrice - (ticketPrice * 50 / 100);
            System.out.println("Ticket Price: Rs." + finalPrice);
        }
        else if (age < 60) {
            finalPrice = ticketPrice;
            System.out.println("Ticket Price: Rs." + finalPrice);
        }
        else {
            finalPrice = ticketPrice - (ticketPrice * 30 / 100);
            System.out.println("Ticket Price: Rs." + finalPrice);
        }

        sc.close();
    }
}
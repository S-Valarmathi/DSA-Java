import java.util.Scanner;
public class ShoppingDiscount {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter purchase amount: ");
        double amount = sc.nextDouble();

        double discountRate;
        double discountAmount;
        double finalAmount;

        if(amount < 0){
            System.out.println("Invalid Amount");
        }

        else if(amount >= 10000){
            discountRate = 20;
            discountAmount = amount * discountRate/100;
            finalAmount = amount - discountAmount;

            System.out.println("Discount: 20%");
            System.out.println("Discount Amount: " + discountAmount);
            System.out.println("finalAmount: " + finalAmount);
        }
        else if(amount >= 5000){
            discountRate = 10;
            discountAmount = amount * discountRate/100;
            finalAmount = amount - discountAmount;

            System.out.println("Discount: 10%");
            System.out.println("Discount Amount: " + discountAmount);
            System.out.println("finalAmount: " + finalAmount);

        }
        else if(amount >= 2000){
            discountRate = 5;
            discountAmount = amount * discountRate/100;
            finalAmount = amount - discountAmount;

            System.out.println("Discount: 5%");
            System.out.println("Discount Amount: " + discountAmount);
            System.out.println("finalAmount: " + finalAmount);
        }
        else{
            System.out.println("No Discount");
            System.out.println("Final Amount: " + amount);
        }
        sc.close();
    }
    
}

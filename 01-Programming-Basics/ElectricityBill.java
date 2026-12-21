import java.util.Scanner;
public class ElectricityBill {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter electricity units: ");
        int units = sc.nextInt();
        int bill;
        if(units < 0){
            System.out.println("Invalid Units");     
        }
        else if(units <= 100){
            bill = units * 1;
            System.out.println("Electricity Bill: Rs. " + bill);
        }
        else if(units <= 200){
            bill = units * 2;
            System.out.println("Electricity Bill: Rs. " + bill);
        }
        else if(units <= 300){
            bill = units * 3;
            System.out.println("Electricity Bill: Rs. " + bill);
        }
        else{
            bill = units * 5;
            System.out.println("Electricity Bill: Rs. " + bill);
        }
        sc.close();
    }
    
}

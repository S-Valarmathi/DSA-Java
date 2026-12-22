import java.util.Scanner;
public class ScholarshipEligibility {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student marks: ");
        int mark = sc.nextInt();
        System.out.print("Enter family income: ");
        double income = sc.nextDouble();

        if(mark < 0 || mark > 100 || income < 0){
            System.out.println("Invalid input");
        }
        else if(mark >= 90 && income <= 200000){
            System.out.println("Full Scholarship");
        }
        else if(mark >= 75 && mark <= 89 && income <= 300000){
            System.out.println("Half Scholorship");
        }
        else if(mark >= 60 && mark <= 74 && income <= 500000){
            System.out.println("Eligible for Scholarship");
        }
        else{
            System.out.println("Not Eligible");
        }
        sc.close();

    }
    
}

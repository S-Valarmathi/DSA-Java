import java.util.Scanner;
public class GradeCalculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your program: ");
        int mark = sc.nextInt();

        if(mark >= 90 && mark <= 100){
            System.out.println("Grade A");
        }
        else if(mark >= 75 && mark < 90){
            System.out.println("Grade B");
        }
        else if(mark >= 50 && mark < 75){
            System.out.println("Grade C");
        }
        else if(mark >= 0 && mark < 50){
            System.out.println("Fail");
        }
        else{
            System.out.println("Invalid Mark");
        }
        sc.close();
    }
    
}

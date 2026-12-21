import java.util.Scanner;
public class IfStatement {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int a = sc.nextInt();
        if(a>=18){
            System.out.println("Eligible to vote");
        }

        sc.close();

    }
    
}

import java.util.Scanner;
public class StudentInput {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter name: ");
        String name = sc.nextLine();

        System.out.println("Enter age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter department: ");
        String department = sc.nextLine();

        System.out.println("Enter percentage: ");
        double percentage = sc.nextDouble();
        
        System.out.println(" Student Details ");
        System.out.println("Name : " + name);
        System.out.println("Age: " + age);
        System.out.println("Department: " + department);
        System.out.println("Percentage: " + percentage);

        sc.close();

    }
    
}

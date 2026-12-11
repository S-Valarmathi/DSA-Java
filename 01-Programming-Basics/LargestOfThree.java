import java.util.Scanner;
public class LargestOfThree {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if(a>b && a>c){
            System.out.println(a + " is the largest number");
        }
        else if(b>a && b>c){
            System.out.println(b + " is the largest number");
        }
        else if(c>a && c>b) {
            System.out.println(c + " is the largest number");
        }
        else if (a==b && b==c){
            System.out.println("All numbers are equal");
        }
        else{
            System.out.println("Two numbers are equal and largest");
        }
        sc.close();
    }
    
}

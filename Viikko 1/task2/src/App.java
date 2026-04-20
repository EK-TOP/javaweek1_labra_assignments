import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Write your solution here
       System.out.println("enter a first number :");
       int intregerA = sc.nextInt();
       
       System.out.println("enter a second number");
       int intregerB = sc.nextInt();

       int sum = intregerA + intregerB;

       System.out.println("Sum:" + sum);
       sc.close();

    }
}
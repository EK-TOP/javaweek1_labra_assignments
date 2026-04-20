import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Write your solution here
        System.out.println ("enter your name:");

        String givenName = sc.nextLine();
        System.out.println("Hello " + givenName + ", welcome to Java programming!");

        sc.close();
    }
}
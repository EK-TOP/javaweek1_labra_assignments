import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Write your solution here
        System.out.println("give a number");
        int N = sc.nextInt();

        if(N >= -1000 && N <= 1000){
            if(N % 2 == 0){
                System.out.println(N + " is even");
            }else {
                System.out.println(N + " is odd");
        }
    }else{
        System.out.println("number hast to be between -1000 and 1000");
    }

    }
}
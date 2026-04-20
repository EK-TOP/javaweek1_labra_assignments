import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Write your solution here
        System.out.println("give a temperature");
        int T = sc.nextInt();

        if (T < -40 || T > 50){
            System.out.println("Temperature has to be between -40 and 50");
        }else{
            if(T < 0){
                System.out.println("Wear a winter jacket.");
            }else if (T > 0 && T < 20){
                System.out.println("A light jacket is enough.");
            }else
                System.out.println("T-shirt weather!");
            }

    }
}
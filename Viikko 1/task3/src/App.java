import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Write your solution here

        System.out.println("give positive width number");
        int widthOne = sc.nextInt();

        System.out.println("give positive height number");
        int heightOne = sc.nextInt();

        int calculation = heightOne * widthOne;

        if(heightOne > 0 && widthOne > 0)
            System.out.println("Area:" + calculation);
        else{
            System.out.println("you need to give poisitive number");
        }
    }
}
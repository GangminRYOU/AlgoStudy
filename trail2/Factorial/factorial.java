import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // Please write your code here.
        System.out.println(factorial(n));
    }

    public static int factorial(int number){
        if(number <= 1){
            return 1;
        }
        return factorial(number - 1) * number;
    }
}
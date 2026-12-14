import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // Please write your code here.
        System.out.println(sum(n));
    }

    public static int sum(int number){
        if(number < 10){
            return number * number;
        }
        return sum(number / 10) + (number % 10) * (number % 10);
    }
}
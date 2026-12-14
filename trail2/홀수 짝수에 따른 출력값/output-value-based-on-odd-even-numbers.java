import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // Please write your code here.
        if(n % 2 == 0){
            System.out.println(funcOne(n));
        } else {
            System.out.println(funcTwo(n));
        }
    }

    public static int funcOne(int number){
        if(number == 2) return 2;
        return funcOne(number - 2) + number;
    }

    public static int funcTwo(int number){
        if(number == 1) return 1;
        return funcTwo(number - 2) + number;
    }
}
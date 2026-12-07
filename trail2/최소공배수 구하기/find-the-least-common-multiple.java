import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        // Please write your code here.
        System.out.println(lcm(n, m));
    }

    public static int gcd(int a, int b){
        int left, right = 0;
        if(a >= b){
            left = a;
            right = b;
        } else {
            right = a;
            left = b;
        }

        while(right > 0){
            int remaining = left % right;
            left = right;
            right = remaining;
        }
        return left;
    }

    public static int lcm(int a, int b){
        int left, right = 0;
        if(a >= b){
            left = a;
            right = b;
        } else {
            right = a;
            left = b;
        }
        return left / gcd(left, right) * right;
    }
}
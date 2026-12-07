import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        // Please write your code here.
        System.out.println(gcd(n, m));
    }

    public static int gcd(int a, int b){
        int big, small = 0;
        if(a >= b){
            big = a;
            small = b;
        } else{
            big = b;
            small = a;
        }
        while(small > 0){
            int remaining = big % small;
            big = small;
            small = remaining;
        }
        return big;
    }
}
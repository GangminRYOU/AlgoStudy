import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // Please write your code here.
        printStars("*", n);
    }

    public static void printStars(String str, int n){
        if(str.length() > n){
            return;
        }

        System.out.println(str);
        printStars(str + "*", n);
    }
}
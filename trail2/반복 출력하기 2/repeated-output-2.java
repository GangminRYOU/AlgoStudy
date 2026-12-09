import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // Please write your code here.
        printCount(0, n);
    }

    public static void printCount(int count, int n){
        if(count == n){
            return;
        }
        System.out.println("HelloWorld");
        printCount(count + 1, n);
    }
}
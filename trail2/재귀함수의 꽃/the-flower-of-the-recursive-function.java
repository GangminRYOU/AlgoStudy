import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // Please write your code here.
        printFlowers(n, 1);
    }

    public static void printFlowers(int from, int to) {
        if (from < to) {
            return;
        }

        System.out.print(from + " ");
        printFlowers(from - 1, to);
        System.out.print(from + " ");
    }

}

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // Please write your code here.
        toN(1, n);
        System.out.println();
        toOne(n, 1);
    }

    public static void toOne(int from, int to) {
        if (from < to) {
            return;
        }
        System.out.print(from + " ");
        toOne(from - 1, to);
    }

    public static void toN(int from, int to) {
        if (from > to) {
            return;
        }
        System.out.print(from + " ");
        toN(from + 1, to);
    }
}

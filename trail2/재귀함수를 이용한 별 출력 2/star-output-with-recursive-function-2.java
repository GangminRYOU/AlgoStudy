import java.util.Scanner;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // Please write your code here.
        printStars(n, 1);
    }

    public static void printStars(int count, int n){
        if(count < n){
            return ;
        }
        printStar(count);
        System.out.println();
        printStars(count - 1,  n);
        printStar(count);
        System.out.println();
    }

    public static void printStar(int count){
        System.out.print(String.join(" ", Collections.nCopies(count, "*")));
    }
}
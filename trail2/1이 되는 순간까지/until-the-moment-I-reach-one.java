import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // Please write your code here.
        System.out.println(countOf(0, n));
    }

    public static int countOf(int count, int number){
        if(number == 1){
            return count;
        }
        if(number % 2 == 0){
            return countOf(count + 1, number / 2);
        } else {
            return countOf(count + 1, number / 3);
        }
    }
}
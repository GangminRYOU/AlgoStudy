import java.util.Scanner;
public class Main {
    final static int[] months = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int d = sc.nextInt();
        // Please write your code here.
        if(isValid(m, d)){
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }

    public static boolean isValid(int month, int day){
        if(month > 12) return false;
        if(months[month - 1] < day){
            return false;
        }
        return true;
    }
    
}
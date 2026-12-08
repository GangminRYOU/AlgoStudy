import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        int B = sc.nextInt();
        int count = 0;
        for(int i = A; i <= B; i++){
            if(isThreeComb(i) || containThreeSixNine(i)) count++;
        }
        System.out.println(count);
    }

    public static boolean isThreeComb(int number){
        return number % 3 == 0;
    }

    public static boolean containThreeSixNine(int target){
        return contain(3, target) || contain(6, target) || contain(9, target);
    }

    public static boolean contain(int num, int target){
        while(target > 0){
            int remaining = target % 10;
            int quotient = target / 10;
            target = quotient;
            if(remaining == num){
                return true;
            }
        }
        return false;
    }
}
import java.util.Scanner;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        // Please write your code here.
        int count = 0;
        for(int i  = a; i <= b; i++){
            if(isPrime(i) && allDigitsSum(i) % 2 == 0){
                count++;
            }
        }
        System.out.println(count);
    }

    public static boolean isPrime(int number){
        for(int i = 2; i < number; i++){
            if(number % i == 0) return false;
        }
        return true;
    }

    public static int allDigitsSum(int number){
        List<Integer> list = new ArrayList<>();
        while(number > 0){
            list.add(number % 10);
            number /= 10;
        }
        return list.stream().mapToInt(Integer::intValue).sum();
    }
}
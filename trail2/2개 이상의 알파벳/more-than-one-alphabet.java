import java.util.*;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String A = sc.next();
        Set set = new HashSet<>();
        set.addAll(Arrays.asList(A.split("")));
        if (set.size() != 1) {
            System.out.println("Yes");
        } else {
            System.out.println("No");

        }
        // Please write your code here.
    }
}

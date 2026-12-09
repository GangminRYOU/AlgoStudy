import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int[] a = new int[n1];
        int[] b = new int[n2];
        for (int i = 0; i < n1; i++)
            a[i] = sc.nextInt();
        for (int i = 0; i < n2; i++)
            b[i] = sc.nextInt();
        // Please write your code here.
        if(isSubArray(a, b)){
            System.out.println("Yes");
        } else{
            System.out.println("No");
        }
    }

    public static boolean isSubArray(int[] wholeSet, int[] subset) {
        int left = 0;

        for (int right = 0; right < wholeSet.length; right++) {
            while (right - left >= subset.length) left++;
            if(right - left + 1 != subset.length) continue;
            int index = 0;
            boolean check = true;
            for (int i = left; i <= right; i++) {
                if (wholeSet[i] != subset[index]) {
                    check = false;
                    break;
                }
                
                index++;
            }
            if(check) return true;
        }
        return false;
    }
}

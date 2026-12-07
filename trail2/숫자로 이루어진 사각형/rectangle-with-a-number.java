import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;
        String row = "";
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                int downCount = down(count);
                row = row + downCount;
                count++;
            }
            System.out.println(String.join(" ", row.split("")));
            row = "";
        }
    }


    private static int down(int number){
        return number % 9 + 1;
    }
}
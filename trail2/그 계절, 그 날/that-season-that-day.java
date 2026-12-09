import java.util.Scanner;
public class Main {
    final static int[] leapYearMonths = {31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
    final static int[] commonYearMonths = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int y = sc.nextInt();
        int m = sc.nextInt();
        int d = sc.nextInt();
        // Please write your code here.
        if(!isValid(y, m, d)){
            System.out.println(-1);
        } else {
            System.out.println(Season.of(m).season);
        }
    }

    static enum Season{
        SPRING("Spring"),
        SUMMER("Summer"),
        FALL("Fall"),
        WINTER("Winter");

        final String season;

        Season(String season){
            this.season = season;
        }

        public static Season of(int month){
            switch(month){
                case 3:
                case 4:
                case 5:
                    return SPRING;
                case 6:
                case 7: 
                case 8:
                    return SUMMER;
                case 9: 
                case 10: 
                case 11:
                    return FALL;
                case 12:
                case 1: 
                case 2:
                    return WINTER;
                default:
                    throw new RuntimeException();
            }
        }
    }

    public static boolean isValid(int year, int month, int day){
        if(isLeapYear(year)){
            return leapYearMonths[month - 1] >= day;
        } else {
            return commonYearMonths[month - 1] >= day;
        }
    }

    public static boolean isLeapYear(int year){
        if(year % 4 == 0 && !(year % 100 == 0) || year % 400 == 0){
            return true;
        }
        return false;
    }
}

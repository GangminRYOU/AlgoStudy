import java.util.Scanner;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        char o = sc.next().charAt(0);
        int c = sc.nextInt();
        // Please write your code here.
        Operator op = Operator.of(o);
        if(op == null){
            System.out.println("False");
        }else {
            System.out.println("" + a + " " + o + " " + c + " = " + new Calculator().calculate(a, c, op));
        }
    }

    static class Calculator {
        public int calculate(int a, int b, Operator op) {
            switch (op) {
                case PLUS:
                    return plus(a, b);
                case MINUS:
                    return minus(a, b);
                case MULTIPLY:
                    return multiply(a, b);
                case DIVIDE:
                    return divide(a, b);
            }
            return 0;
        }

        public int plus(int a, int b) {
            return a + b;
        }

        public int minus(int a, int b) {
            return a - b;
        }

        public int multiply(int a, int b) {
            return a * b;
        }

        public int divide(int a, int b) {
            return a / b;
        }
    }

    static enum Operator {
        PLUS('+'),
        MINUS('-'),
        MULTIPLY('*'),
        DIVIDE('/');
        final char op;
        Operator(char op) {
            this.op = op;
        }

        public static Operator of(char c) {
            return Arrays.asList(Operator.values())
                    .stream()
                    .filter(it -> it.op == c)
                    .findAny()
                    .orElse(null);
        }
    }
}

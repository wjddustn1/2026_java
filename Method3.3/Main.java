import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(value(n, 1, 2));
    }

    static int value(int n, int first, int second) {
        if (n == 1) return first;
        if (n == 2) return second;
        return value(n - 1, second, first * second % 100);
    }
}
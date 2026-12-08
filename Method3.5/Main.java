import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        System.out.println(digitProduct(a * b * c));
    }

    static int digitProduct(int n) {
        if (n == 0) return 1;
        int digit = n % 10;
        if (digit == 0) return digitProduct(n / 10);
        return digit * digitProduct(n / 10);
    }
}
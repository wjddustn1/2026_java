import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        show(n);
        System.out.println();
    }

    static void show(int n) {
        if (n <= 2) {
            System.out.print(n);
            return;
        }
        show(n - 2);
        System.out.print(" " + n);
    }
}
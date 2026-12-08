import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int x = sc.nextInt();
        int best = sc.nextInt();
        for (int i = 1; i < n; i++) {
            int a = sc.nextInt();
            if (Math.abs(a - x) < Math.abs(best - x)) {
                best = a;
            }
        }
        System.out.println(best);
    }
}
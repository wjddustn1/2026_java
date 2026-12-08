import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long r = (long) Math.sqrt(n);
        while (r * r > n) r--;
        while ((r + 1) * (r + 1) <= n) r++;
        StringBuilder sb = new StringBuilder();
        for (int d = 1; d <= r; d++) {
            if (n % d == 0) {
                if (sb.length() > 0) sb.append(" ");
                sb.append(d);
            }
        }
        System.out.println(sb);
    }
}

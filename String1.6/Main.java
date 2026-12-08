import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        while (s.length() > 1) {
            int p = sc.nextInt();
            if (p > s.length()) {
                p = s.length();
            }
            s = s.substring(0, p - 1) + s.substring(p);
            System.out.println(s);
        }
    }
}
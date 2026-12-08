import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.next();
        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lower = "abcdefghijklmnopqrstuvwxyz";
        String digits = "0123456789";
        String result = "";
        for (int i = 0; i < text.length(); i++) {
            String ch = text.substring(i, i + 1);
            int idx = upper.indexOf(ch);
            if (idx >= 0) {
                result += lower.substring(idx, idx + 1);
            } else if (lower.indexOf(ch) >= 0 || digits.indexOf(ch) >= 0) {
                result += ch;
            }
        }
        System.out.println(result);
    }
}
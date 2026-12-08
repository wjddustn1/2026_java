import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String word = sc.next();
        String ch = sc.next();
        int idx = word.indexOf(ch);
        if (idx == -1) {
            System.out.println("No");
        } else {
            System.out.println(idx);
        }
    }
}
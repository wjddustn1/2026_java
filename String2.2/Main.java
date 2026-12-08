import java.util.Scanner;

public class Main {
    public static String trimLeading(String text, String target) {
        // TODO: 명세에 맞게 메서드를 완성하시오.
                String result = text;
        while (result.length() > 0 && result.substring(0, 1).equals(target)) {
            result = result.substring(1);
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        for (int tc = 0; tc < t; tc++) {
            String text = sc.nextLine();
            String target = sc.nextLine();
            String result = trimLeading(text, target);
            if (result.length() == 0) System.out.println("EMPTY");
            else System.out.println(result);
        }
        sc.close();
    }
}
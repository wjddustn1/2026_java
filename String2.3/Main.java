import java.util.Scanner;

public class Main {
    public static int countOccurrences(String text, String key) {
        // TODO: 겹치는 등장도 각각 세어 반환하시오.
        
           int count = 0;
        for (int i = 0; i + key.length() <= text.length(); i++) {
            if (text.substring(i, i + key.length()).equals(key)) {
                count++;
            }
        }
        return count;
    }

    public static int totalOccurrences(String[] words, String key) {
        // TODO: countOccurrences를 호출하여 전체 등장 횟수를 반환하시오.
                int total = 0;
        for (int i = 0; i < words.length; i++) {
            total += countOccurrences(words[i], key);
        }
        return total;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        for (int tc = 0; tc < t; tc++) {
            int n = sc.nextInt();
            sc.nextLine();
            String[] words = new String[n];
            for (int i = 0; i < n; i++) words[i] = sc.nextLine();
            String key = sc.nextLine();
            System.out.println(totalOccurrences(words, key));
        }
        sc.close();
    }
}
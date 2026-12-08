import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        int num = 1;
        String word = "";
        line = line + " ";
        for (int i = 0; i < line.length(); i++) {
            String ch = line.substring(i, i + 1);
            if (ch.equals(" ")) {
                if (word.length() > 0) {
                    System.out.println(num + ". " + word);
                    num++;
                    word = "";
                }
            } else {
                word += ch;
            }
        }
    }
}

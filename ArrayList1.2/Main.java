import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void moveFirst(ArrayList<Integer> list) {
        if (list.isEmpty()) {
            return;
        }
        list.add(list.remove(0));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            ArrayList<Integer> list = new ArrayList<Integer>();
            for (int j = 0; j < n; j++) {
                list.add(sc.nextInt());
            }
            moveFirst(list);
            System.out.print(list.size());
            for (int j = 0; j < list.size(); j++) {
                System.out.print(" " + list.get(j));
            }
            System.out.println();
        }
    }
}

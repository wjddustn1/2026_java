import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println(squareDifference(a, b));
    }

    static int squareDifference(int a, int b) {
        int big = a > b ? a : b;
        int small = a > b ? b : a;
        return big * big - small * small;
    }
}

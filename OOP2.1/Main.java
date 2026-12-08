import java.util.Scanner;

class Counter {
    private int value;

    public Counter(int value) {
        this.value = value;
    }

    public static Counter increase(Counter counter, int amount) {
        counter.value += amount;
        return counter;
    }

    public int getValue() {
        return value;
    }
}


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int x = sc.nextInt();
            int y = sc.nextInt();
            Counter first = new Counter(a);
            Counter second = new Counter(b);
            Counter alias = Counter.increase(first, x);
            Counter.increase(alias, y);
            System.out.println(first.getValue() + " " + second.getValue() + " " + (alias == first));
        }
    }
}

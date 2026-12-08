import java.util.Scanner;

class Order {
    private static final int UNIT_PRICE = 1000;
    private static int count = 0;
    private int quantity;

    public Order() {
        this(1);
    }

    public Order(int quantity) {
        this.quantity = quantity;
        count++;
    }

    public void add() {
        add(1);
    }

    public void add(int amount) {
        quantity += amount;
    }

    public int getTotalPrice() {
        return quantity * UNIT_PRICE;
    }

    public static int getCount() {
        return count;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int a = sc.nextInt();
            int x = sc.nextInt();
            Order first = new Order();
            Order second = new Order(a);
            first.add(x);
            second.add();
            System.out.println(first.getTotalPrice() + " " + second.getTotalPrice() + " " + Order.getCount());
        }
    }
}

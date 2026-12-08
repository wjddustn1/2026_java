import java.util.Scanner;

class VendingMachine {
    private int price;
    private int stock;
    private int sales;

    public VendingMachine(int price, int stock) {
        this.price = price;
        this.stock = stock;
        this.sales = 0;
    }

    public boolean buy(int paid) {
        if (stock >= 1 && paid >= price) {
            stock--;
            sales += price;
            return true;
        }
        return false;
    }

    public int getStock() {
        return stock;
    }

    public int getSales() {
        return sales;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int price = sc.nextInt();
            int stock = sc.nextInt();
            int firstPaid = sc.nextInt();
            int secondPaid = sc.nextInt();
            int thirdPaid = sc.nextInt();
            VendingMachine machine = new VendingMachine(price, stock);
            boolean first = machine.buy(firstPaid);
            boolean second = machine.buy(secondPaid);
            boolean third = machine.buy(thirdPaid);
            System.out.println(first + " " + second + " " + third + " "
                    + machine.getStock() + " " + machine.getSales());
        }
    }
}

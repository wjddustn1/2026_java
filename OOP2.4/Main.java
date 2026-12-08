import java.util.Scanner;

class GiftCard {
    private int balance;

    public GiftCard(int balance) {
        this.balance = balance;
    }

    public void charge(int amount) {
        balance += amount;
    }

    public boolean send(GiftCard other, int amount) {
        if (balance < amount) {
            return false;
        }
        balance -= amount;
        other.balance += amount;
        return true;
    }

    public int getBalance() {
        return balance;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();
            int x = sc.nextInt();
            int y = sc.nextInt();
            GiftCard first = new GiftCard(a);
            GiftCard second = new GiftCard(b);
            first.charge(c);
            boolean sent = first.send(second, x);
            boolean returned = second.send(first, y);
            System.out.println(sent + " " + returned + " " + first.getBalance() + " " + second.getBalance());
        }
    }
}

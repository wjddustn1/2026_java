import java.util.Scanner;

class Balance {
    private int balance;

    public Balance(int initialBalance) {
        balance = initialBalance;
    }

    public void deposit(int amount) {

        balance += amount;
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
            int initialBalance = sc.nextInt();
            int a = sc.nextInt();
            int b = sc.nextInt();
            Balance account = new Balance(initialBalance);
            account.deposit(a);
            account.deposit(b);
            System.out.println(account.getBalance());
        }
    }
}

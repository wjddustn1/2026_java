public class Main {
    public static void main(String[] args) {
        System.out.println("first");
        print();
        System.out.println("second");
        print();
        System.out.println("third");
        print();
    }

    static void print() {
        for (int i = 0; i < 10; i++) {
            System.out.print("@");
        }
        System.out.println();
    }
}
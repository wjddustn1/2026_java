import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] score = new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                score[i][j] = sc.nextInt();
            }
        }
        printStudents(score);
        printSubjects(score);
    }

    static void printStudents(int[][] score) {
        for (int i = 0; i < 3; i++) {
            int sum = 0;
            for (int j = 0; j < 3; j++) {
                System.out.print(score[i][j] + " ");
                sum += score[i][j];
            }
            System.out.println(sum);
        }
    }

    static void printSubjects(int[][] score) {
        int total = 0;
        for (int j = 0; j < 3; j++) {
            int sum = 0;
            for (int i = 0; i < 3; i++) {
                sum += score[i][j];
            }
            System.out.print(sum + " ");
            total += sum;
        }
        System.out.println(total);
    }
}
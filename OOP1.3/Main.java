import java.util.Scanner;

class ScoreLog {
    private int total;
    private int count;

    public ScoreLog() {
        total = 0;
        count = 0;
    }

    public void record(int score) {
         total += score;
        count++;
    }

    public int getAverage() {
        // 평균을 반환하시오.
        if (count == 0) {
            return 0;
        }
        return total / count;
    }

    public int getTotal() {
        return total;
    }

    public int getCount() {
        return count;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            ScoreLog log = new ScoreLog();
            for (int k = 0; k < n; k++) {
                log.record(sc.nextInt());
            }
            int average = log.getAverage();
            System.out.println(log.getTotal() + " " + log.getCount() + " " + average);
        }
    }
}

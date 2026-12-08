import java.util.Scanner;

class ScoreLog {
    private int[] scores;

    public ScoreLog(int[] scores) {
        this.scores = new int[scores.length];
        for (int i = 0; i < scores.length; i++) {
            this.scores[i] = scores[i];
        }
    }

    public void update(int index, int score) {
        scores[index] = score;
    }

    public int[] getScores() {
        int[] copy = new int[scores.length];
        for (int i = 0; i < scores.length; i++) {
            copy[i] = scores[i];
        }
        return copy;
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
            int z = sc.nextInt();
            int[] data = {a, b, c};
            ScoreLog log = new ScoreLog(data);
            data[0] = x;
            int[] snapshot = log.getScores();
            snapshot[1] = y;
            log.update(2, z);
            int[] result = log.getScores();
            System.out.println(snapshot[2] + " " + result[0] + " " + result[1] + " " + result[2]);
        }
    }
}

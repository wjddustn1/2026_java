import java.util.Scanner;
import java.util.ArrayList;

class Student {
    private String name;
    private int score;

    public Student(String name, int score) {
        this.name = name;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }
}

public class Main {
    public static Student removeFirstBelow(ArrayList<Student> students, int limit) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getScore() < limit) {
                return students.remove(i);
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            int limit = sc.nextInt();
            ArrayList<Student> students = new ArrayList<Student>();
            for (int j = 0; j < n; j++) {
                students.add(new Student(sc.next(), sc.nextInt()));
            }
            Student removed = removeFirstBelow(students, limit);
            if (removed == null) {
                System.out.println("NONE");
            } else {
                System.out.println(removed.getName() + " " + removed.getScore());
            }
            System.out.println(students.size());
            for (int j = 0; j < students.size(); j++) {
                Student s = students.get(j);
                System.out.println(s.getName() + " " + s.getScore());
            }
        }
    }
}

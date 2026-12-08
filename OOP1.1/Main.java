import java.util.Scanner;

class Profile {
    private String name;
    private int level;

    public Profile(String name, int level) {
        this.name = name;
        this.level = level;
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            String name = sc.next();
            int level = sc.nextInt();
            Profile profile = new Profile(name, level);
            System.out.println(profile.getName() + " " + profile.getLevel());
        }
    }
}

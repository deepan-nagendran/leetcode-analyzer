import java.util.*;

public class Main {
    static List<Problem> problems = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1. Add Problem");
            System.out.println("2. View Stats");
            System.out.println("3. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                addProblem();
            } else if (choice == 2) {
                Analyzer.showStats(problems);
            } else {
                break;
            }
        }
    }

    static void addProblem() {
        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Difficulty: ");
        String difficulty = sc.nextLine();

        System.out.print("Topic: ");
        String topic = sc.nextLine();

        System.out.print("Time: ");
        int time = sc.nextInt();
        sc.nextLine();

        problems.add(new Problem(name, difficulty, topic, time));
        System.out.println("Added!");
    }
}
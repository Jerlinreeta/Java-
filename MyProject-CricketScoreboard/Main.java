package a;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CricketDAO dao = new CricketDAO();

        while (true) {
            System.out.println("\n--- Cricket Scoreboard ---");
            System.out.println("1. Add Runs");
            System.out.println("2. Add Wicket");
            System.out.println("3. Show Score");
            System.out.println("4. Add Player");
            System.out.println("5. Show Players");
            System.out.println("6. Reset Score");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter runs (0,1,2,3,4,6): ");
                    int runs = sc.nextInt();
                    dao.addRuns(runs);
                    break;

                case 2:
                    dao.addWicket();
                    break;

                case 3:
                    dao.showScore();
                    break;

                case 4:
                    System.out.print("Enter player name: ");
                    String name = sc.nextLine();
                    dao.addPlayer(name);
                    System.out.println("Player added.");
                    break;

                case 5:
                    dao.showPlayers();
                    break;

                case 6:
                    dao.resetScore();
                    break;

                case 7:
                    System.out.println("Goodbye...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
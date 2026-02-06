package a;

public class CricketDAO {

    private Cricket match = new Cricket();

    public void addRuns(int runs) {
        match.addRuns(runs);
    }

    public void addWicket() {
        match.addWicket();
    }

    public void resetScore() {
        match.reset();
        System.out.println("Scoreboard reset.");
    }

    public void addPlayer(String name) {
        match.addPlayer(name);
    }

    public void showPlayers() {
        if (match.getPlayers().isEmpty()) {
            System.out.println("No players added.");
            return;
        }

        System.out.println("--- Player List ---");
        int i = 1;
        for (String p : match.getPlayers()) {
            System.out.println(i++ + ". " + p);
        }
    }

    public void showScore() {
        System.out.println(match);
    }
}
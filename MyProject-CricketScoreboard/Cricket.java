package a;

import java.util.ArrayList;
import java.util.List;

public class Cricket {

    // Encapsulated fields
    private int runs;
    private int wickets;
    private int balls;
    private final int MAX_WICKETS = 10;

    private List<String> players;

    // Constructor
    public Cricket() {
        this.runs = 0;
        this.wickets = 0;
        this.balls = 0;
        this.players = new ArrayList<>();
    }

    // Getters & setters
    public int getRuns() {
        return runs;
    }

    public int getWickets() {
        return wickets;
    }

    public int getBalls() {
        return balls;
    }

    public void addRuns(int run) {
        this.runs += run;
        this.balls++;
    }

    public void addWicket() {
        if (wickets < MAX_WICKETS) {
            wickets++;
            balls++;
        }
    }

    public void reset() {
        runs = 0;
        wickets = 0;
        balls = 0;
        players.clear();
    }

    public void addPlayer(String name) {
        players.add(name);
    }

    public List<String> getPlayers() {
        return players;
    }

    public String getOvers() {
        return (balls / 6) + "." + (balls % 6);
    }

    public double getRunRate() {
        if (balls == 0) return 0.0;
        return runs / (balls / 6.0);
    }

    @Override
    public String toString() {
        return "Score: " + runs + "/" + wickets +
                " | Overs: " + getOvers() +
                " | Run Rate: " + String.format("%.2f", getRunRate());
    }
}
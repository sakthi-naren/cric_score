package com.sakthi_naren.cric_score.Data.dto;

public class ScoreCard {
    private int score = 0;
    private int wickets = 0;
    private int extras = 0;
    private final int totalOvers;
    private final Over[] overs;

    public ScoreCard(int totalOvers) {
        this.totalOvers = totalOvers;
        this.overs = new Over[totalOvers];
    }

    public void addScore(int score) {
        this.score += score;
    }

    public void addWicket() {
        this.wickets++;
    }

    public void addExtras(int extras) {
        this.extras += extras;
    }

    public int getScore() {
        return score;
    }

    public int getWickets() {
        return wickets;
    }

    public int getExtras() {
        return extras;
    }

    public int getTotalOvers() {
        return totalOvers;
    }

    public void setOvers(int index , Over over) {
        this.overs[index] = over;
    }

    public Over[] getOvers() {
        return overs;
    }
}

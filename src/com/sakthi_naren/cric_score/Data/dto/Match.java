package com.sakthi_naren.cric_score.Data.dto;

public class Match {
    private final Team teamA;
    private final Team teamB;
    private Toss toss;
    private Innings firstInnings;
    private Innings secondInnings;
    private final int totalOvers;

    public Match(int totalOvers , Team teamA , Team teamB) {
        this.totalOvers = totalOvers;
        this.teamA = teamA;
        this.teamB = teamB;
    }

    public Toss getToss() {
        return toss;
    }

    public void setToss(Toss toss) {
        this.toss = toss;
    }

    public Innings getFirstInnings() {
        return firstInnings;
    }

    public void setFirstInnings(Innings firstInnings) {
        this.firstInnings = firstInnings;
    }

    public Innings getSecondInnings() {
        return secondInnings;
    }

    public void setSecondInnings(Innings secondInnings) {
        this.secondInnings = secondInnings;
    }

    public Team getTeamA() {
        return teamA;
    }

    public Team getTeamB() {
        return teamB;
    }

    public int getTotalOvers() {
        return totalOvers;
    }
}

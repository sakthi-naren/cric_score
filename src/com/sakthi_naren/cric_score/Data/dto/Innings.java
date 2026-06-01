package com.sakthi_naren.cric_score.Data.dto;

public class Innings {
    private final Team batting;
    private final Team bowling;
    private ScoreCard scoreCard;


    public Innings(Team team1, Team team2, int totalOvers) {
        this.batting = team1;
        this.bowling = team2;
        this.scoreCard = new ScoreCard(totalOvers);
    }

    public Team getBatting() {
        return batting;
    }

    public Team getBowling() {
        return bowling;
    }

    public ScoreCard getScoreCard() {
        return scoreCard;
    }


}



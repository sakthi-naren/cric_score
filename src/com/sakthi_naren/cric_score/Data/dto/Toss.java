package com.sakthi_naren.cric_score.Data.dto;

public class Toss {
    private Team tossWinner;
    private TossSide chooseTo;

    public Team getTossWinner() {
        return tossWinner;
    }

    public void setTossWinner(Team tossWinner) {
        this.tossWinner = tossWinner;
    }
}

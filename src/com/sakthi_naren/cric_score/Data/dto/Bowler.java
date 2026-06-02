package com.sakthi_naren.cric_score.Data.dto;

public interface Bowler {
    public int getOversBowled();
    public void addOversBowled();
    public void addRunsConceded(int score);
    public int getRunsConceded();
    public void addWicket();
    public int getWicket();
    public int getEconomy();
    public void addMaiden();
    public int getMaidenCount();
    BowlerType getBowlingType();

}

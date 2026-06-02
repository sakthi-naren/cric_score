package com.sakthi_naren.cric_score.Data.dto;

public class Player implements Batter, Bowler {
    private final String name;
    private final int jerseyNumber;
    private final String id;
    private int score;
    private int ballsFaced;
    private int foursCount;
    private int sixCount;
    private int oversBowled;
    private int runsConceded;
    private int maiden;
    private int wickets;
    private final BatsmanType batType;
    private final BowlerType bowlingType;

     public Player(String name, int jerseyNumber , BatsmanType batType , BowlerType bowlingType) {
        this.name = name;
        this.jerseyNumber = jerseyNumber;
        this.id = name + "_" + jerseyNumber;
        this.batType = batType;
        this.bowlingType = bowlingType;
    }

    public String getId() {
        return id;
    }

    public BowlerType getBowlingType() {
        return bowlingType;
    }


    public int getJerseyNumber() {
        return this.jerseyNumber;
    }

    public String getName() {
        return this.name;
    }

    @Override
    public BatsmanType getBatType() {
        return batType;
    }

    @Override
    public int getScore() {
        return this.score;
    }

    @Override
    public void addScore(int score) {
        this.score += score;
    }

    @Override
    public int getBallsFaced() {
        return this.ballsFaced;
    }

    @Override
    public void addBallsFaced() {
        this.ballsFaced++;
    }

    @Override
    public int getFoursCount() {
        return this.foursCount;
    }

    @Override
    public int getSixCount() {
        return this.sixCount;
    }

    @Override
    public void addFour() {
        this.foursCount++;
    }

    @Override
    public void addSix() {
        this.sixCount++;
    }

    @Override
    public int getStrikeRate() {
        if (this.ballsFaced == 0) return 0;
        return (int) (((double) this.score / this.ballsFaced) * 100);
    }

    @Override
    public int getOversBowled() {
        return this.oversBowled;
    }

    @Override
    public void addOversBowled() {
        this.oversBowled++;
    }

    @Override
    public void addRunsConceded(int score) {
        this.runsConceded += score;
    }

    @Override
    public int getRunsConceded() {
        return runsConceded;
    }

    @Override
    public void addWicket() {
        this.wickets++;
    }

    @Override
    public int getWicket() {
        return this.wickets;
    }

    @Override
    public int getEconomy() {
        if (this.oversBowled == 0) return 0;
        return this.runsConceded / this.oversBowled;
    }

    @Override
    public void addMaiden() {
        this.maiden++;
    }

    @Override
    public int getMaidenCount() {
        return maiden;
    }
}

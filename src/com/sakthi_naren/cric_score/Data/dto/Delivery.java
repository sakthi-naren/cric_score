package com.sakthi_naren.cric_score.Data.dto;

public class Delivery {
    private Bowler bowledBy;
    private Batter facedBy;
    private int runs;
    private boolean isWide;
    private boolean isNoBall;
    private boolean isWicket;
    private Wicket wicketDetails;

    public Delivery(Bowler bowledBy , Batter facedBy) {
        this.bowledBy = bowledBy;
        this.facedBy = facedBy;
    }

    public int getRuns() {
        return runs;
    }

    public void setRuns(int runs) {
        this.runs = runs;
    }

    public boolean isWide() {
        return isWide;
    }

    public void setWide(boolean wide) {
        isWide = wide;
    }

    public boolean isNoBall() {
        return isNoBall;
    }

    public void setNoBall(boolean noBall) {
        isNoBall = noBall;
    }

    public boolean isWicket() {
        return isWicket;
    }

    public void setWicket(boolean wicket) {
        isWicket = wicket;
    }

    public Wicket getWicketDetails() {
        return wicketDetails;
    }

    public void setWicketDetails(Wicket wicketDetails) {
        this.wicketDetails = wicketDetails;
    }
}

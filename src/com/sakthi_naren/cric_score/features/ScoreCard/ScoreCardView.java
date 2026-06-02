package com.sakthi_naren.cric_score.features.ScoreCard;

import com.sakthi_naren.cric_score.Data.dto.Innings;
import com.sakthi_naren.cric_score.Data.dto.Match;
import com.sakthi_naren.cric_score.Data.dto.Player;
import com.sakthi_naren.cric_score.features.Util;

public class ScoreCardView extends Util {
    public void displayScoreCard(Match match) {
        printL("\nDETAILED SCORECARD");
        displayInnings(match.getFirstInnings());
        displayInnings(match.getSecondInnings());
    }

    private void displayInnings(Innings innings) {
        printL("\n" + innings.getBatting().teamName() + " Batting:");
        printL(String.format("%-20s %-5s %-5s %-5s %-5s %-5s", "Player", "R", "B", "4s", "6s", "SR"));
        for (Player p : innings.getBatting().players()) {
            if (p.getBallsFaced() > 0) {
                printL(String.format("%-20s %-5d %-5d %-5d %-5d %-5d",
                        p.getName(), p.getScore(), p.getBallsFaced(), p.getFoursCount(), p.getSixCount(), p.getStrikeRate()));
            }
        }
        printL("Total: " + innings.getScoreCard().getScore() + "/" + innings.getScoreCard().getWickets());
        printL("Extras: " + innings.getScoreCard().getExtras());

        printL("\n" + innings.getBowling().teamName() + " Bowling:");
        printL(String.format("%-20s %-5s %-5s %-5s %-5s %-5s", "Player", "O", "M", "R", "W", "Econ"));
        for (Player p : innings.getBowling().players()) {
            if (p.getOversBowled() > 0) {
                printL(String.format("%-20s %-5d %-5d %-5d %-5d %-5d",
                        p.getName(), p.getOversBowled(), p.getMaidenCount(), p.getRunsConceded(), p.getWicket(), p.getEconomy()));
            }
        }
    }
}
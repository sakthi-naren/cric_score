package com.sakthi_naren.features.Over;

import com.sakthi_naren.Data.dto.*;
import java.util.Random;
import java.util.List;

public class OversModel {
    private final OversView view;
    private final Random random = new Random();
    private final com.sakthi_naren.features.Util util = new com.sakthi_naren.features.Util();
    private Player striker;
    private Player nonStriker;
    private int nextBatsmanIdx;

    public OversModel(OversView view) {
        this.view = view;
    }

    private boolean isFreeHit = false;

    public void simulateInnings(Innings innings, int targetScore) {
        Team battingTeam = innings.getBatting();
        Team bowlingTeam = innings.getBowling();
        ScoreCard scoreCard = innings.getScoreCard();
        int totalOvers = scoreCard.getTotalOvers();

        striker = battingTeam.players().get(0);
        nonStriker = battingTeam.players().get(1);
        nextBatsmanIdx = 2;
        isFreeHit = false;
        Player previousBowler = null;

        view.printInningsHeader(battingTeam.teamName(), targetScore);
        int maxOversPerBowler = (totalOvers + 4) / 5;

        for (int i = 0; i < totalOvers; i++) {
            if (scoreCard.getWickets() >= 10 || (targetScore != -1 && scoreCard.getScore() >= targetScore)) {
                break;
            }

            List<Bowler> bowlers = bowlingTeam.bowlers();
            Player bowler;
            do {
                int bowlerIdx = view.getBowlerChoice(bowlers);
                bowler = (Player) bowlers.get(bowlerIdx);
                if (bowler == previousBowler) {
                    util.printErrorMessage("!!! A BOWLER CANNOT BOWL TWO CONSECUTIVE OVERS !!!");
                } else if (bowler.getOversBowled() >= maxOversPerBowler) {
                    util.printErrorMessage(String.format("!!! %s HAS ALREADY BOWLED THEIR MAXIMUM (%d) OVERS !!!", bowler.getName(), maxOversPerBowler));
                    bowler = previousBowler; // Force continue
                }
            } while (bowler == previousBowler);
            
            previousBowler = bowler;

            Over over = new Over();
            simulateOver(i, over, scoreCard, bowler, battingTeam, targetScore);
            scoreCard.setOvers(i, over);
            bowler.addOversBowled();

            swapStriker();
            
            view.printOverSummary(i + 1, scoreCard.getScore(), scoreCard.getWickets(), bowler.getName());
        }
    }

    private void simulateOver(int overNum, Over over, ScoreCard scoreCard, Player bowler, Team battingTeam, int targetScore) {
        int legalBalls = 0;
        while (legalBalls < 6) {
            if (scoreCard.getWickets() >= 10 || (targetScore != -1 && scoreCard.getScore() >= targetScore)) {
                break;
            }

            LegalDelivery legalDelivery = new LegalDelivery();
            boolean isLegal = simulateDelivery(overNum, legalBalls + 1, legalDelivery, scoreCard, bowler, battingTeam);
            
            util.getString("Press Enter for next ball...");
            
            if (isLegal) {
                legalBalls++;
                over.addLegalDelivery(legalDelivery);
            }
        }
    }

    private boolean simulateDelivery(int overNum, int ballNum, LegalDelivery legalDelivery, ScoreCard scoreCard, Player bowler, Team battingTeam) {
        Delivery delivery = new Delivery(bowler, striker);
        int ballTypeRand = random.nextInt(10000);
        
        if (ballTypeRand < 1) { // Dead Ball
            view.printDelivery(overNum, ballNum, bowler.getName(), striker.getName(), "DEAD BALL", "Re-bowl");
            return false;
        } else if (ballTypeRand < 334) { // No Ball (1/30)
            delivery.setNoBall(true);
            int runsOffBat = generateRuns(true); // No wicket on No Ball
            delivery.setRuns(1 + runsOffBat);
            scoreCard.addScore(1 + runsOffBat);
            scoreCard.addExtras(1);
            striker.addScore(runsOffBat);
            if (runsOffBat == 4) striker.addFour();
            if (runsOffBat == 6) striker.addSix();
            bowler.addRunsConceded(1 + runsOffBat);
            
            isFreeHit = true;
            legalDelivery.addDelivery(delivery);
            String comment = String.format("+%d runs (Free Hit Next!)", 1 + runsOffBat);
            view.printDelivery(overNum, ballNum, bowler.getName(), striker.getName(), "NO BALL", comment);
            if (runsOffBat % 2 != 0) swapStriker();
            return false;
        } else if (ballTypeRand < 2001) { // Wide (1/6)
            delivery.setWide(true);
            int extraRuns = generateWideRuns(); // 0, 1, 2, 3, 4 (No 6)
            delivery.setRuns(1 + extraRuns);
            scoreCard.addScore(1 + extraRuns);
            scoreCard.addExtras(1 + extraRuns);
            bowler.addRunsConceded(1 + extraRuns);
            legalDelivery.addDelivery(delivery);
            view.printDelivery(overNum, ballNum, bowler.getName(), striker.getName(), "WIDE", "+" + (1 + extraRuns) + " Extras");
            if (extraRuns % 2 != 0) swapStriker();
            return false;
        } else { // Legal
            handleLegalBall(overNum, ballNum, delivery, scoreCard, bowler, battingTeam);
            legalDelivery.addDelivery(delivery);
            isFreeHit = false; // Free hit ends after a legal ball
            return true;
        }
    }

    private int generateRuns(boolean noWicket) {
        int outcome = random.nextInt(noWicket ? 110 : 120);
        if (outcome < 10) return -1; // Wicket (only if noWicket is false)
        if (outcome < 25) return 0;
        if (outcome < 65) return 1;
        if (outcome < 85) return 2;
        if (outcome < 90) return 3;
        if (outcome < 110) return 4;
        return 6;
    }

    private int generateWideRuns() {
        int outcome = random.nextInt(100);
        if (outcome < 80) return 0; // Most wides are just 1 run
        if (outcome < 90) return 1;
        if (outcome < 95) return 2;
        if (outcome < 98) return 3;
        return 4; // Keeper miss
    }

    private void handleLegalBall(int overNum, int ballNum, Delivery delivery, ScoreCard scoreCard, Player bowler, Team battingTeam) {
        striker.addBallsFaced();
        int runs = generateRuns(false);
        
        if (runs == -1) { // Wicket outcome
            if (isFreeHit) {
                // Free Hit: Only Run Out possible
                if (random.nextInt(100) < 30) { // 30% chance a wicket outcome on Free Hit is a Run Out
                    handleWicket(overNum, ballNum, delivery, scoreCard, bowler, battingTeam, WicketType.RUN_OUT_STRIKER_END);
                } else {
                    delivery.setRuns(0);
                    view.printDelivery(overNum, ballNum, bowler.getName(), striker.getName(), "0", "Dot Ball (Free Hit Safe!)");
                }
            } else {
                handleWicket(overNum, ballNum, delivery, scoreCard, bowler, battingTeam, null);
            }
        } else {
            processRuns(runs, overNum, ballNum, delivery, scoreCard, bowler);
        }
    }

    private void processRuns(int runs, int overNum, int ballNum, Delivery delivery, ScoreCard scoreCard, Player bowler) {
        delivery.setRuns(runs);
        striker.addScore(runs);
        scoreCard.addScore(runs);
        bowler.addRunsConceded(runs);
        if (runs == 4) striker.addFour();
        if (runs == 6) striker.addSix();
        
        String comment = (runs == 4) ? "FOUR!" : (runs == 6) ? "SIX!!!" : (runs == 0) ? "Dot Ball" : runs + " runs";
        if (isFreeHit) comment += " (Free Hit!)";
        view.printDelivery(overNum, ballNum, bowler.getName(), striker.getName(), String.valueOf(runs), comment);
        
        if (runs % 2 != 0) swapStriker();
    }

    private void handleWicket(int overNum, int ballNum, Delivery delivery, ScoreCard scoreCard, Player bowler, Team battingTeam, WicketType forcedType) {
        scoreCard.addWicket();
        
        WicketType type = forcedType;
        if (type == null) {
            WicketType[] types = WicketType.values();
            type = types[random.nextInt(types.length)];
        }
        
        // Bowler only gets credit if it's not a run out
        if (type != WicketType.RUN_OUT_STRIKER_END && type != WicketType.RUN_OUT_NON_STRIKER_END) {
            bowler.addWicket();
        }

        Wicket wicket = new Wicket(type, striker);
        delivery.setWicket(true);
        delivery.setWicketDetails(wicket);
        
        view.printDelivery(overNum, ballNum, bowler.getName(), striker.getName(), "WICKET", type.toString() + (isFreeHit ? " (Free Hit!)" : ""));
        view.printWicketCommentary(striker.getName(), type.toString(), bowler.getName());
        
        if (nextBatsmanIdx < battingTeam.players().size()) {
            striker = battingTeam.players().get(nextBatsmanIdx++);
            util.printL("Next batsman: " + striker.getName());
        }
    }

    private void swapStriker() {
        Player temp = striker;
        striker = nonStriker;
        nonStriker = temp;
    }
}

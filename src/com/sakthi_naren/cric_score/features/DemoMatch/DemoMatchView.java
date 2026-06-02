package com.sakthi_naren.cric_score.features.DemoMatch;

import com.sakthi_naren.cric_score.Data.dto.Match;
import com.sakthi_naren.cric_score.features.ScoreCard.ScoreCardView;
import com.sakthi_naren.cric_score.features.Util;

public class DemoMatchView {
    private final DemoMatchModel model = new DemoMatchModel(this);
    private final Util view = new Util();
    private final int MAX_OVERS_IN_A_MATCH = 20;
    private final int MIN_OVERS_IN_A_MATCH = 5;

    public void init() {
        getNumberOfOversFromUser();
    }

    private void getNumberOfOversFromUser() {
        printDemoMatchHeader();
        int totalOvers;
        boolean isValid = false;
        do {
            totalOvers = view.getInteger("Enter total number of Overs for the match (5 to 20): ");
            if (totalOvers >= MIN_OVERS_IN_A_MATCH && totalOvers <= MAX_OVERS_IN_A_MATCH) {
                isValid = true;
                model.initiateMatch(totalOvers);
            } else {
                view.printErrorMessage(String.format("!!! PLEASE ENTER OVERS BETWEEN %d AND %d !!!", MIN_OVERS_IN_A_MATCH, MAX_OVERS_IN_A_MATCH));
            }
        } while (!isValid);
    }

    private void printDemoMatchHeader() {
        view.printL("""
                ========================================================================================================
                DEMO MATCH MODE
                ========================================================================================================""");
    }

    public void printInningsStart(int inningsNum, int target) {
        view.printEmptyLine();
        if (inningsNum == 1) {
            view.printL("--- First Innings Starts ---");
        } else {
            view.printL("--- Second Innings Starts (Target: " + target + ") ---");
        }
    }

    public void displayFinalResult(Match match) {
        int score1 = match.getFirstInnings().getScoreCard().getScore();
        int score2 = match.getSecondInnings().getScoreCard().getScore();
        int wickets1 = match.getFirstInnings().getScoreCard().getWickets();
        int wickets2 = match.getSecondInnings().getScoreCard().getWickets();
        String team1 = match.getFirstInnings().getBatting().teamName();
        String team2 = match.getSecondInnings().getBatting().teamName();

        view.printEmptyLine();
        view.printL("====================");
        view.printL("FINAL RESULT");
        view.printL("====================");
        view.printL(team1 + ": " + score1 + "/" + wickets1);
        view.printL(team2 + ": " + score2 + "/" + wickets2);

        if (score2 > score1) {
            view.printL(team2 + " won by " + (10 - wickets2) + " wickets!");
        } else if (score2 < score1) {
            view.printL(team1 + " won by " + (score1 - score2) + " runs!");
        } else {
            view.printL("It's a TIE!");
        }

        new ScoreCardView().displayScoreCard(match);
    }
}

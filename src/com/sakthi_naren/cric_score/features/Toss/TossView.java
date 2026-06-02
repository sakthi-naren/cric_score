package com.sakthi_naren.cric_score.features.Toss;

import com.sakthi_naren.cric_score.Data.dto.Match;
import com.sakthi_naren.cric_score.features.Util;

public class TossView {
    private final Util util = new Util();
    private final TossModel model = new TossModel(this);

    public void performToss(Match match) {
        util.printL("--- TOSS ---");
        model.performToss(match);
    }

    public int getTossSideFromUser(String teamName) {
        int choice;
        do {
            choice = util.getInteger(String.format("""
                %s, Select Toss Side:
                1. HEADS
                2. TAILS
                Your choice: """, teamName));
            if (choice < 1 || choice > 2) {
                util.printErrorMessage("!!!ENTER VALID CHOICE (1 or 2)!!!");
            }
        } while (choice < 1 || choice > 2);
        return choice;
    }

    public int getBatBowlChoiceFromUser(String teamName) {
        int choice;
        do {
            choice = util.getInteger(String.format("""
                %s won the Toss! Choose:
                1. BATTING
                2. BOWLING
                Your choice: """, teamName));
            if (choice < 1 || choice > 2) {
                util.printErrorMessage("!!!ENTER VALID CHOICE (1 or 2)!!!");
            }
        } while (choice < 1 || choice > 2);
        return choice;
    }

    public void printTossWinner(String teamName) {
        util.printL(teamName + " won the toss!");
    }

    public void printTossCaller(String teamName) {
        util.printL(teamName + " will call the toss.");
    }

    public void printComputerCall(String teamName, String call) {
        util.printL(teamName + " called " + call + ".");
    }

    public void printTossChoice(String teamName, String choice) {
        util.printL(teamName + " elected to " + choice + " first.");
        util.printEmptyLine();
    }

    public void printTossResult(String result) {
        util.printL("It's " + result + "!");
    }
}

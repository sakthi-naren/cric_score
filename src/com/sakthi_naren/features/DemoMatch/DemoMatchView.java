package com.sakthi_naren.features.DemoMatch;

import com.sakthi_naren.features.Util;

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
}

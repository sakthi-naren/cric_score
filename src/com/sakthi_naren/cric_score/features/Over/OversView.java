package com.sakthi_naren.cric_score.features.Over;

public class OversView {
    private final com.sakthi_naren.cric_score.features.Util util = new com.sakthi_naren.cric_score.features.Util();
    private final OversModel model = new OversModel(this);

    public void simulateInnings(com.sakthi_naren.cric_score.Data.dto.Innings innings, int targetScore) {
        model.simulateInnings(innings, targetScore);
    }

    public void printOverSummary(int overNum, int score, int wickets, String bowlerName) {
        util.printL("-".repeat(60));
        util.printL(String.format("End of Over %d | Score: %d/%d | Bowler: %s", overNum, score, wickets, bowlerName));
        util.printL("-".repeat(60));
    }

    public void printDelivery(int over, int ball, String bowler, String batter, String outcome, String extraInfo) {
        String ballCount = String.format("%d.%d", over, ball);
        String commentary = String.format("%-5s %s to %s: %s", ballCount, bowler, batter, outcome);
        if (!extraInfo.isEmpty()) {
            commentary += " (" + extraInfo + ")";
        }
        util.printL(commentary);
    }

    public void printWicketCommentary(String batterName, String wicketType, String bowlerName) {
        util.printL(String.format("!!! WICKET !!! %s is OUT (%s) b %s", batterName, wicketType, bowlerName));
    }

    public void printInningsHeader(String teamName, int target) {
        util.printEmptyLine();
        util.printL("=".repeat(60));
        String header = teamName + " INNINGS";
        if (target != -1) header += " (Target: " + target + ")";
        util.printL(header);
        util.printL("=".repeat(60));
    }

    public int getBowlerChoice(java.util.List<com.sakthi_naren.cric_score.Data.dto.Bowler> bowlers) {
        util.printL("\nSelect Bowler for the next over:");
        for (int i = 0; i < bowlers.size(); i++) {
            com.sakthi_naren.cric_score.Data.dto.Player p = (com.sakthi_naren.cric_score.Data.dto.Player) bowlers.get(i);
            util.printL(String.format("%d. %-20s (O: %d, W: %d, R: %d)", 
                i + 1, p.getName(), p.getOversBowled(), p.getWicket(), p.getRunsConceded()));
        }
        
        int choice;
        do {
            choice = util.getInteger("Your choice: ");
            if (choice < 1 || choice > bowlers.size()) {
                util.printErrorMessage("!!! ENTER VALID BOWLER NUMBER !!!");
            }
        } while (choice < 1 || choice > bowlers.size());
        
        return choice - 1;
    }

    public void printConsecutiveOverError() {
        util.printErrorMessage("!!! A BOWLER CANNOT BOWL TWO CONSECUTIVE OVERS !!!");
    }

    public void printMaxOversError(String bowlerName, int maxOvers) {
        util.printErrorMessage(String.format("!!! %s HAS ALREADY BOWLED THEIR MAXIMUM (%d) OVERS !!!", bowlerName, maxOvers));
    }

    public void printNextBatter(String batterName) {
        util.printL("Next batsman: " + batterName);
    }

    public void waitForNextBall() {
        util.getString("Press Enter for next ball...");
    }
}

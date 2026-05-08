package com.sakthi_naren.features.DemoMatch;

import com.sakthi_naren.Data.dto.Match;
import com.sakthi_naren.Data.repository.PreBuiltData;
import com.sakthi_naren.features.Team.TeamView;
import com.sakthi_naren.features.Toss.TossView;
import com.sakthi_naren.features.Over.OversView;
import com.sakthi_naren.features.Over.OversModel;

class DemoMatchModel {
    private final DemoMatchView view;
    private final TossView tossView;
    private final TeamView teamView;
    private final com.sakthi_naren.features.Util util = new com.sakthi_naren.features.Util();
    private PreBuiltData demoData;
    private Match match;


    DemoMatchModel(DemoMatchView view) {
        this.view = view;
        this.tossView = new TossView();
        this.teamView = new TeamView();
    }


    public void initiateMatch(int totalOvers) {
        this.demoData = new PreBuiltData();
        assignTeamIntoMatch(this.match , this.demoData , totalOvers);
        this.teamView.initTeamView(this.match);
        this.tossView.performToss(this.match);
        startMatch();
    }

    private void startMatch() {
        OversView oversView = new OversView();
        OversModel oversModel = new OversModel(oversView);

        util.printEmptyLine();
        util.printL("--- First Innings Starts ---");
        oversModel.simulateInnings(match.getFirstInnings(), -1);
        int target = match.getFirstInnings().getScoreCard().getScore() + 1;

        util.printEmptyLine();
        util.printL("--- Second Innings Starts (Target: " + target + ") ---");
        oversModel.simulateInnings(match.getSecondInnings(), target);

        displayResult();
    }

    private void displayResult() {
        int score1 = match.getFirstInnings().getScoreCard().getScore();
        int score2 = match.getSecondInnings().getScoreCard().getScore();
        String team1 = match.getFirstInnings().getBatting().teamName();
        String team2 = match.getSecondInnings().getBatting().teamName();

        util.printEmptyLine();
        util.printL("====================");
        util.printL("FINAL RESULT");
        util.printL("====================");
        util.printL(team1 + ": " + score1 + "/" + match.getFirstInnings().getScoreCard().getWickets());
        util.printL(team2 + ": " + score2 + "/" + match.getSecondInnings().getScoreCard().getWickets());

        if (score2 >= score1 + 1) {
            util.printL(team2 + " won by " + (10 - match.getSecondInnings().getScoreCard().getWickets()) + " wickets!");
        } else if (score2 < score1) {
            util.printL(team1 + " won by " + (score1 - score2) + " runs!");
        } else {
            util.printL("It's a TIE!");
        }
        
        new com.sakthi_naren.features.ScoreCard.ScoreCardView().displayScoreCard(match);
    }

    private void assignTeamIntoMatch(Match match, PreBuiltData demoData , int totalOvers) {
        this.match = new Match(totalOvers , demoData.getTeamIndia() , demoData.getTeamAustralia());
    }
}

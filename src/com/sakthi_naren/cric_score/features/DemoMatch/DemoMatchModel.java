package com.sakthi_naren.cric_score.features.DemoMatch;

import com.sakthi_naren.cric_score.Data.dto.Match;
import com.sakthi_naren.cric_score.Data.repository.PreBuiltData;
import com.sakthi_naren.cric_score.features.Team.TeamView;
import com.sakthi_naren.cric_score.features.Toss.TossView;
import com.sakthi_naren.cric_score.features.Over.OversView;

class DemoMatchModel {
    private final DemoMatchView view;
    private final TossView tossView;
    private final TeamView teamView;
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

        view.printInningsStart(1, -1);
        oversView.simulateInnings(match.getFirstInnings(), -1);
        int target = match.getFirstInnings().getScoreCard().getScore() + 1;

        view.printInningsStart(2, target);
        oversView.simulateInnings(match.getSecondInnings(), target);

        displayResult();
    }

    private void displayResult() {
        view.displayFinalResult(match);
    }

    private void assignTeamIntoMatch(Match match, PreBuiltData demoData , int totalOvers) {
        this.match = new Match(totalOvers , demoData.getTeamIndia() , demoData.getTeamAustralia());
    }
}

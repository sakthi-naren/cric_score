package com.sakthi_naren.cric_score.features.Team;

import com.sakthi_naren.cric_score.Data.dto.Match;
import com.sakthi_naren.cric_score.Data.dto.Team;

class TeamModel {
    private final TeamView view;
    private Match match;

    TeamModel(TeamView view) {
        this.view = view;
    }

    public void initiateTeamPrinting(Match match) {
        this.match = match;
        Team teamA = this.match.getTeamA();
        Team teamB = this.match.getTeamB();
        this.view.printMatchHeader(teamA.teamName() , teamB.teamName());
        this.view.displayTeamRoster(teamA);
        this.view.displayTeamRoster(teamB);
    }
}

package com.sakthi_naren.cric_score.features.Team;

import com.sakthi_naren.cric_score.Data.dto.Match;
import com.sakthi_naren.cric_score.Data.dto.Team;
import com.sakthi_naren.cric_score.Data.dto.Player;
import com.sakthi_naren.cric_score.features.Util;

public class TeamView {
    private final TeamModel model;
    private final Util util;

    public TeamView() {
        this.model = new TeamModel(this);
        this.util = new Util();
    }
    public void initTeamView(Match match) {
        this.model.initiateTeamPrinting(match);
    }

    void printMatchHeader(String teamA, String teamB) {
        util.printL("\n" + "=".repeat(50));
        util.printL(String.format("%s vs %s", teamA, teamB));
        util.printL("=".repeat(50));
    }

    public void displayTeamRoster(Team team) {
        util.printL("\n--- " + team.teamName() + " ROSTER ---");
        util.printL(String.format("%-4s %-20s %-15s %-15s", "No.", "Player Name", "Role", "Special"));
        util.printL("-".repeat(55));
        for (Player p : team.players()) {
            String role = (p.getBowlingType() != null) ? "All-Rounder" : "Batter";
            String special = "";
            if (p.equals(team.captain())) special += " (C)";
            if (p.equals(team.wicketKeeper())) special += " (WK)";
            
            util.printL(String.format("%-4d %-20s %-15s %-15s", 
                p.getJerseyNumber(), p.getName(), role, special));
        }
    }
}

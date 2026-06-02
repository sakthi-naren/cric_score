package com.sakthi_naren.cric_score.features.Toss;

import com.sakthi_naren.cric_score.Data.dto.Match;
import com.sakthi_naren.cric_score.Data.dto.Team;
import com.sakthi_naren.cric_score.Data.dto.Toss;
import com.sakthi_naren.cric_score.Data.dto.Innings;
import java.util.Random;

class TossModel {
    private final TossView view;
    private final Random random = new Random();

    TossModel(TossView view) {
        this.view = view;
    }

    public void performToss(Match match) {
        Team teamA = match.getTeamA();
        Team teamB = match.getTeamB();
        
        // Randomly pick which team calls the toss
        int callerIdx = random.nextInt(2);
        Team caller = (callerIdx == 0) ? teamA : teamB;
        Team nonCaller = (callerIdx == 0) ? teamB : teamA;
        
        view.printTossCaller(caller.teamName());
        
        int callSide;
        if (caller == teamA) {
            callSide = view.getTossSideFromUser(caller.teamName()) - 1;
        } else {
            callSide = random.nextInt(2);
            String callStr = (callSide == 0) ? "HEADS" : "TAILS";
            view.printComputerCall(caller.teamName(), callStr);
        }
        
        // 0 for Heads, 1 for Tails
        int tossResult = random.nextInt(2);
        String resultStr = (tossResult == 0) ? "HEADS" : "TAILS";
        view.printTossResult(resultStr);

        Team winner, loser;
        if (callSide == tossResult) {
            winner = caller;
            loser = nonCaller;
        } else {
            winner = nonCaller;
            loser = caller;
        }
        
        Toss toss = new Toss();
        toss.setTossWinner(winner);
        view.printTossWinner(winner.teamName());
        
        int choice;
        if (winner == teamA) {
            choice = view.getBatBowlChoiceFromUser(winner.teamName()) - 1;
        } else {
            choice = random.nextInt(2); // Computer choice
        }

        String choiceStr = (choice == 0) ? "BATTING" : "BOWLING";
        view.printTossChoice(winner.teamName(), choiceStr);
        
        match.setToss(toss);
        
        if (choice == 0) { // Winner bats first
            setupInnings(match, winner, loser);
        } else { // Winner bowls first
            setupInnings(match, loser, winner);
        }
    }

    private void setupInnings(Match match, Team battingFirst, Team battingSecond) {
        match.setFirstInnings(new Innings(battingFirst, battingSecond, match.getTotalOvers()));
        match.setSecondInnings(new Innings(battingSecond, battingFirst, match.getTotalOvers()));
    }
}

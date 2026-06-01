package com.sakthi_naren.cric_score.Data.repository;

import com.sakthi_naren.cric_score.Data.dto.*;

import java.util.ArrayList;
import java.util.List;

public class PreBuiltData {
    private final List<Player> teamIndia = new ArrayList<>();
    private final List<Player> teamAustralia = new ArrayList<>();
    private final List<Bowler> indianBowlers = new ArrayList<>();
    private final List<Bowler> australianBowlers = new ArrayList<>();
    private Team indianTeam;
    private Team australianTeam;



    public PreBuiltData () {
    }

//    team india
    private final String[] indianPlayerName = {
            "Rohit Sharma",
            "Shubman Gill",
            "Virat Kohli",
            "Shreyas Iyer",
            "KL Rahul",
            "Suryakumar Yadav",
            "Ravindra Jadeja",
            "Mohammed Shami",
            "Jasprit Bumrah",
            "Kuldeep Yadav",
            "Mohammed Siraj"
    };
    private final int[] indJerseyNumbers = {45, 77, 18, 96, 1, 63, 8, 11, 93, 23, 73};
    private final BatsmanType[] indBatType = {
            BatsmanType.RIGHT_HANDED ,
            BatsmanType.RIGHT_HANDED ,
            BatsmanType.RIGHT_HANDED ,
            BatsmanType.RIGHT_HANDED ,
            BatsmanType.RIGHT_HANDED ,
            BatsmanType.RIGHT_HANDED ,
            BatsmanType.LEFT_HANDED ,
            BatsmanType.RIGHT_HANDED ,
            BatsmanType.RIGHT_HANDED ,
            BatsmanType.LEFT_HANDED ,
            BatsmanType.RIGHT_HANDED
    };
    private final BowlerType[] indBowlType = {
            null,
            null,
            null,
            null,
            null,
            null,
            BowlerType.SPIN,
            BowlerType.SEAM,
            BowlerType.SEAM,
            BowlerType.SPIN,
            BowlerType.SEAM
    };

//    team australia
    private final String[] australianPlayersName = {
            "David Warner",
            "Travis Head",
            "Mitchell Marsh",
            "Steve Smith",
            "Marnus Labuschagne",
            "Glenn Maxwell",
            "Josh Inglis",
            "Pat Cummins",
            "Mitchell Starc",
            "Adam Zampa",
            "Josh Hazlewood"
    };
    private final int[] ausJerseyNumbers = {31, 62, 77, 33, 32, 30, 48, 30, 56, 46, 38};
    private final BatsmanType[] ausBatType = {
            BatsmanType.LEFT_HANDED ,
            BatsmanType.LEFT_HANDED ,
            BatsmanType.RIGHT_HANDED ,
            BatsmanType.RIGHT_HANDED ,
            BatsmanType.RIGHT_HANDED ,
            BatsmanType.RIGHT_HANDED ,
            BatsmanType.RIGHT_HANDED ,
            BatsmanType.RIGHT_HANDED ,
            BatsmanType.LEFT_HANDED ,
            BatsmanType.RIGHT_HANDED ,
            BatsmanType.LEFT_HANDED
    };
    private final BowlerType[] ausBowlType = {
            null,
            null,
            null,
            null,
            null,
            BowlerType.SPIN,
            null,
            BowlerType.SEAM,
            BowlerType.SEAM,
            BowlerType.SPIN,
            BowlerType.SEAM
    };


    private void generateTeamIndia() {
        Player captain = null;
        Player wicketKeeper = null;
        for(int index = 0 ; index < 11 ; index++) {
            Player p = new Player(indianPlayerName[index], indJerseyNumbers[index] ,  indBatType[index] , indBowlType[index]);
            teamIndia.add(p);
            if(p.getName().equals("Rohit Sharma")) captain = p;
            if(p.getName().equals("KL Rahul")) wicketKeeper = p;
            if(p.getBowlingType() != null) indianBowlers.add(p);
        }
        indianTeam = new Team("INDIA", teamIndia , indianBowlers , captain , wicketKeeper);
    }

    private void generateTeamAustralia() {
        Player captain = null;
        Player wicketKeeper = null;

        for(int index = 0 ; index < 11 ; index++) {
            Player p = new Player(australianPlayersName[index], ausJerseyNumbers[index] ,  ausBatType[index] , ausBowlType[index]);
            teamAustralia.add(p);
            if(p.getName().equals("Pat Cummins")) captain = p;
            if(p.getName().equals("Josh Inglis")) wicketKeeper = p;
            if(p.getBowlingType() != null) australianBowlers.add(p);
        }
        australianTeam = new Team("AUSTRALIA" , teamAustralia , australianBowlers , captain , wicketKeeper);
    }

    public Team getTeamIndia() {
        if(indianTeam == null) this.generateTeamIndia();
        return indianTeam;
    }

    public Team getTeamAustralia() {
        if(australianTeam == null) this.generateTeamAustralia();
        return australianTeam;
    }
}

package com.sakthi_naren.cric_score.Data.dto;

import java.util.List;

public record Team(String teamName, List<Player> players, List<Bowler> bowlers, Player captain, Player wicketKeeper) {
}



package com.sakthi_naren.cric_score.Data.dto;

public class Wicket {
    private final WicketType type;
    private final Player player;


    public Wicket(WicketType type, Player player) {
        this.type = type;
        this.player = player;
    }

    public WicketType getType() {
        return type;
    }

    public Player getPlayer() {
        return player;
    }
}

package com.sakthi_naren.cric_score.Data.dto;

public interface Batter {
      int getScore();
      void addScore(int score);
      int getBallsFaced();
      void addBallsFaced();
      int getFoursCount();
      int getSixCount();
      void addFour();
      void addSix();
      int getStrikeRate();
      BatsmanType getBatType();
}

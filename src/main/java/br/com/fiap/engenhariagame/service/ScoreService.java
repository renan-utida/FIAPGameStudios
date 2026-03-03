package br.com.fiap.engenhariagame.service;

import br.com.fiap.engenhariagame.domain.Player;

public class ScoreService {

    public void addScore(Player player, int points){
        player.addScore(points);
    }

    public void applyPenalty(Player player){
        player.addScore(-5);
    }

    public int getScore(Player player){
        return player.getScore();
    }
}

package br.com.fiap.engenhariagame.ui;

import br.com.fiap.engenhariagame.application.GameEngine;
import br.com.fiap.engenhariagame.domain.Mission;
import br.com.fiap.engenhariagame.domain.Player;
import br.com.fiap.engenhariagame.service.AdvancedMissionValidatorService;
import br.com.fiap.engenhariagame.service.BasicMissionValidatorService;

public class Main {
    public static void main(String[] args) {

        Player player = new Player("Renan");

        Mission mission1 = new Mission("Configurar Rede", 4);
        Mission mission2 = new Mission("Implementar API", 7);
        Mission mission3 = new Mission("Deploy em Produção", 6);

        System.out.println("=== ENGENHARIA GAME 🎮 ===\n");

        System.out.println("Validador Básico (dificuldade <= 5)");
        GameEngine basicEngine = new GameEngine(new BasicMissionValidatorService());
        printMissionResult(basicEngine.executeMission(player, mission1), mission1, player);
        printMissionResult(basicEngine.executeMission(player, mission2), mission2, player);

        GameEngine advancedEngine = new GameEngine(new AdvancedMissionValidatorService());
        System.out.println("\nValidador Avançado (dificuldade par)");
        printMissionResult(advancedEngine.executeMission(player, mission3), mission3, player);

        System.out.println("\nJogador : " + player.getName());
        System.out.println("Pontuação Final: " + player.getScore() + " pts");
    }

    private static void printMissionResult(boolean success, Mission mission, Player player) {
        String status = success ? "Sucesso!" : "Falhou! ";
        String pontos = success ? "+" + (mission.getDifficulty() * 10) + " pts" : "-5 pts";
        System.out.println(status + " | Missão: " + mission.getName() +
                " | Dificuldade: " + mission.getDifficulty() +
                " | Pontos: " + pontos +
                " | Score atual: " + player.getScore());
    }
}
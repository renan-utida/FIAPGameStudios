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

        // Usando validador para tarefa básica (dificuldade <= 5)
        GameEngine basicEngine = new GameEngine(new BasicMissionValidatorService());
        System.out.println("=== Validador Básico ===");
        System.out.println("Missão 1: " + basicEngine.executeMission(player, mission1));
        System.out.println("Missão 2: " + basicEngine.executeMission(player, mission2));

        // Usando validador para tarefa avançada (dificuldade par)
        GameEngine advancedEngine = new GameEngine(new AdvancedMissionValidatorService());
        System.out.println("\n=== Validador Avançado ===");
        System.out.println("Missão 3: " + advancedEngine.executeMission(player, mission3));

        System.out.println("\nPontuação final de " + player.getName() + ": " + player.getScore());
    }
}
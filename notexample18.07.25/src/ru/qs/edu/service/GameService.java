package ru.qs.edu.service;

import ru.qs.edu.units.Mage;
import ru.qs.edu.units.Rogue;
import ru.qs.edu.units.Unit;
import ru.qs.edu.units.Warrior;
import ru.qs.edu.units.Archer;

import java.io.IO;


public class GameService {
    private Unit[] team1, team2;
    private IOService ioService;
    private int numberUnit;

    public GameService() {
        this.ioService = new IOService();
        numberUnit = ioService.getNumberUnit();
        this.team1 = new Unit[numberUnit];
        this.team2 = new Unit[numberUnit];
        generateTeam();
    }

    private void generateTeam() {
        for (int i = 0; i < numberUnit; i++) {
            team1[i] = randomUnit(i);
            team2[i] = randomUnit(i);
        }
    }

    public int generateStats(int max, int min) {
        return min + (int) (Math.random() * (max - min + 1));
    }

    int value;

    private Unit randomUnit(int number) {
        value = (int) (Math.random() * 100);
        if (value < 25) {
            return new Warrior("Warrior" + number, generateStats(100, 60), generateStats(5, 0), true);
        }
        if (value >= 25 && value < 50) {
            return new Mage("Mage" + number, generateStats(60, 40), generateStats(25, 15), true);
        }
        if (value >= 50 && value < 75) {
            return new Rogue("Rogue" + number, generateStats(60, 40), generateStats(5, 0), true);
        }
        if (value >= 75) {
            return new Archer("Archer" + number, generateStats(70, 50), generateStats(10, 5), true);
        }
        return null;
    }

    public void startGame() {
        int curUnitTeam1 = 0;
        int curUnitTeam2 = 0;
        int roundCount = 1;

        while (curUnitTeam1 < numberUnit && curUnitTeam2 < numberUnit) {
            System.out.println("Round " + roundCount);
            System.out.println(IOService.GREEN + "================================" + IOService.RESET);
            System.out.println(IOService.RED + "Combat log" + IOService.RESET);
            System.out.println("--------------------------------");
            while (team1[curUnitTeam1].isAlive() && team2[curUnitTeam2].isAlive()) {
                if (team1[curUnitTeam1].isAlive()) {
                    int dmg = team1[curUnitTeam1].attack(team2[curUnitTeam2]);
                    ioService.printCombatLog(dmg, 1);
                    System.out.println("--------------------------------");
                }
                if (team2[curUnitTeam2].isAlive()) {
                    int dmg = team2[curUnitTeam2].attack(team1[curUnitTeam1]);
                    ioService.printCombatLog(dmg, 2);
                    System.out.println("--------------------------------");
                }
            }

            ioService.printUnitState(1, team1[curUnitTeam1]);
            ioService.printUnitState(2, team2[curUnitTeam2]);

            if (team1[curUnitTeam1].isAlive()) {
                curUnitTeam2++;
                roundCount++;
                System.out.println(IOService.GREEN + "================================" + IOService.RESET);
                System.out.println(IOService.RED + "Team 1 " + IOService.RESET + "has won this round");
                System.out.println(IOService.GREEN + "===============================" + IOService.RESET);
            } else {
                curUnitTeam1++;
                roundCount++;
                System.out.println(IOService.GREEN + "================================" + IOService.RESET);
                System.out.println(IOService.RED + "Team 2 " + IOService.RESET + "has won this round");
                System.out.println(IOService.GREEN + "================================" + IOService.RESET);
            }
        }
        if (curUnitTeam1 < numberUnit) {
            ioService.win(1);
        } else {
            ioService.win(2);
        }
    }
}
package ru.qs.edu.service;

import ru.qs.edu.units.Unit;

import java.util.Scanner;

public class IOService {
    private Scanner in;
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String MAGENTA = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";

    public IOService() {
        this.in = new Scanner(System.in);
    }

    public int getNumberUnit() {
        System.out.println("How many units in each team: ");
        return in.nextInt();
    }

    public void printCombatLog(int dmg, int teamNumber) {
            System.out.println(RED + "Team " + teamNumber + "'s" + RESET + " unit strikes for " + RED + dmg + RESET + " damage");
    }

    public void printUnitState(int teamNumber, Unit unit) {
            System.out.println(GREEN + "================================" + RESET);
            System.out.println(RED + "Team " + teamNumber + RESET);
            unit.printInfo();
    }


    public void win(int teamNumber) {
        System.out.println(YELLOW + "👑 Team " + teamNumber + " is victorious 👑" + RESET);
    }
}
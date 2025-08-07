package ru.qs.edu.units;

import ru.qs.edu.service.IOService;

public class Rogue extends Unit {
    private int dodge;

    public Rogue(String name, int hp, int dodge, boolean alive) {
        super(name, hp, alive);
        this.dodge = dodge;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println(IOService.BLUE + "Dodges left: " + IOService.RESET + dodge);
    }

    public void getDmg(int dmg) {
        if (dodge > 0 && Math.random() > 0.80) {
            dodge--;
        } else {
            hp -= dmg * 2;
        }
    }

    public int attack(Unit unit) {
        if(unit.isAlive()) {
            unit.getDmg(15);
            return 15;
        }
        return 0;
    }
}


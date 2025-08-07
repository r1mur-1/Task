package ru.qs.edu.units;

import ru.qs.edu.service.IOService;

public class Mage extends Unit {
    private int mp;

    public Mage(String name, int hp, int mp, boolean alive) {
        super(name, hp, alive);
        this.mp = mp;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println(IOService.BLUE + "Mp: " + IOService.RESET + mp);
    }

    public void getDmg(int dmg) {
        hp -= dmg;
    }

    public int attack(Unit unit) {
        if (unit.isAlive()) {
            if (mp > 4) {
                unit.getDmg(40);
                mp -= 5;
                return 40;
            } else {
                unit.getDmg(5);
                return 5;
            }
        }
        return 0;
    }
}
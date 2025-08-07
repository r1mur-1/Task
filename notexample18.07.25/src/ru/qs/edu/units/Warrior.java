package ru.qs.edu.units;

import ru.qs.edu.service.IOService;

public class Warrior extends Unit {
    private int rage;

    public Warrior(String name, int hp, int rage, boolean alive) {
        super(name, hp, alive);
        this.rage = rage;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println(IOService.BLUE + "Rage: " + IOService.RESET + rage);
    }

    public void getDmg(int dmg) {
        if (rage > 0) {
            hp -= dmg * 2;
            rage++;
        } else {
            hp -= dmg;
            rage++;
        }
    }

    public int attack(Unit unit) {
        if (unit.isAlive()) {
            if (rage > 0) {
                unit.getDmg(35);
                rage = rage - 2;
                return 35;
            } else {
                unit.getDmg(10);
                return 10;
            }
        }
        return 10;
    }
}

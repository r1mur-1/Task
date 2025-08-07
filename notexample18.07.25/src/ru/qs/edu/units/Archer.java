package ru.qs.edu.units;

import ru.qs.edu.service.IOService;

public class Archer extends Unit {
    private int arrows;

    public Archer(String name, int hp, int arrows, boolean alive) {
        super(name, hp, alive);
        this.arrows = arrows;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println(IOService.BLUE + "Arrows: " + IOService.RESET + arrows);
    }

    @Override
    public void getDmg(int dmg) {
        hp -= dmg;
    }

    @Override
    public int attack(Unit unit) {
        if (unit.isAlive()) {
            if (arrows > 0) {
                if (Math.random() > 0.80) {
                    unit.getDmg(45);
                    return 45;
                } else {
                    unit.getDmg(25);
                    return 25;
                }
            } else {
                unit.getDmg(5);
                return 5;
            }
        }
        return 0;
    }
}

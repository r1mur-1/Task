package ru.qs.edu.units;


import ru.qs.edu.service.IOService;

public abstract class Unit {
    protected String name;
    protected int hp;
    protected boolean alive;

    public Unit(String name, int hp, boolean alive) {
        this.name = name;
        this.hp = hp;
        this.alive = alive;
    }

    public void printInfo() {
        System.out.println(name + IOService.BLUE + " (HP: " + IOService.RESET + hp + ")");
    }

    public int getHp() {
        return hp;
    }

    public abstract void getDmg(int dmg);
    public abstract int attack(Unit unit);

    public boolean isAlive() {
        if (hp <= 0) {
            alive = false;
        }
        return alive;
    }
}

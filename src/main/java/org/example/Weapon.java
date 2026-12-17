package org.example;

public enum Weapon {
    SWORD(15, 25),
    SPEAR(25, 5),
    BOW(10, 50);

    private final int damage;
    private final double attackSpeed;


    Weapon(int damage, double attackSpeed) {
        this.damage = damage;
        this.attackSpeed = attackSpeed;
    }

    public int getDamage() {
        return damage;
    }

    public double getAttackSpeed() {
        return attackSpeed;
    }
}

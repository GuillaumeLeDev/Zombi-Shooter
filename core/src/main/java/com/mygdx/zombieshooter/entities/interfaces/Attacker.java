package com.mygdx.zombieshooter.entities.interfaces;

public interface Attacker {
    boolean canAttack();
    void resetAttack();
    int getDamage();
    boolean isAttack();
}

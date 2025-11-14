package com.mygdx.zombieshooter.entities;

import com.mygdx.zombieshooter.entities.enums.AttackType;
import com.mygdx.zombieshooter.entities.interfaces.Attacker;

public abstract class Weapon {
    protected int damage;
    protected float cooldown;
    private float timer = 0f;

    public Weapon(int damage, float cooldown){
        this.damage = damage;
        this.cooldown = cooldown;
    }

    public void update(float delta){
        if (timer > 0f) {
            timer -= delta;
        };
    }

    public boolean canAttack(){
        return timer <= 0f;
    }

    public void resetCooldown(){
        timer = cooldown;
    }

    public abstract void attack(Attacker attacker, float originX, float originY, float targetX, float targetY, AttackType type);

    public int getDamage() {
        return damage;
    }

    public void dispose(){};
}

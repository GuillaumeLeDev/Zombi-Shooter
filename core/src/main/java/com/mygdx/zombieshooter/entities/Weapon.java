package com.mygdx.zombieshooter.entities;

import com.mygdx.zombieshooter.entities.enums.AttackType;
import com.mygdx.zombieshooter.entities.interfaces.Attacker;

public abstract class Weapon {
    protected int bulletDamage;
    protected float bulletCooldown;
    protected int meleeDamage;
    protected float meleeCooldown;
    private float timer = 0f;
    protected int meleeRange;

    public Weapon(int bulletDamage, float bulletCooldown, int meleeDamage, float meleeCooldown, int meleeRange){
        this.bulletDamage = bulletDamage;
        this.bulletCooldown = bulletCooldown;
        this.meleeDamage = meleeDamage;
        this.meleeCooldown = meleeCooldown;
        this.meleeRange = meleeRange;

    }

    public void update(float delta){
        if (timer > 0f) {
            timer -= delta;
        };
    }

    public boolean canAttack(){
        return timer <= 0f;
    }

    public void resetBulletCooldown(){
        timer = bulletCooldown;
    }

    public void resetMeleeCooldown(){
        timer = meleeCooldown;
    }

    public abstract void attack(Attacker attacker, float originX, float originY, float targetX, float targetY, AttackType type);

    public int getBulletDamage() {
        return bulletDamage;
    }
    public int getMeleeDamage(){ return meleeDamage; }

    public void dispose(){};

    public int getMeleeRange(){
        return meleeRange;
    }
}

package com.mygdx.zombieshooter.entities;

public class Weapon {
    protected int damage;
    protected float bulletSpeed;
    protected float range;
    protected float cooldown;
    protected String path;

    private float timeLastShot;

    public Weapon(int damage, float bulletSpeed, float range, float cooldown, String path){
        this.damage = damage;
        this.bulletSpeed = bulletSpeed;
        this.range =range;
        this.cooldown =cooldown;
        this.path = path;
    }

    public void update(float delta){
        timeLastShot += delta;
    }

    public boolean canShoot(){
        return timeLastShot >=1f / cooldown;
    }

    public Bullet tryShoot(float startX, float startY, float cibleX, float cibleY){
        if (!canShoot()){
            return null;
        }

        timeLastShot = 0f;

        return new Bullet(startX, startY, cibleX, cibleY, damage, bulletSpeed, path, range);
    }

    public int getDamage() {
        return damage;
    }
}

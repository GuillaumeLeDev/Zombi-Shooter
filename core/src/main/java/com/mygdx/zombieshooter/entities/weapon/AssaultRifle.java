package com.mygdx.zombieshooter.entities.weapon;

import com.badlogic.gdx.graphics.Texture;
import com.mygdx.zombieshooter.entities.Bullet;
import com.mygdx.zombieshooter.entities.Weapon;
import com.mygdx.zombieshooter.entities.enums.AttackType;
import com.mygdx.zombieshooter.entities.interfaces.Attacker;
import com.mygdx.zombieshooter.ui.AudioManger;

import java.util.List;

public class AssaultRifle extends Weapon {

    private float speed;
    private float range;
    private Texture texture;
    private final List<Bullet> bullets;

    public AssaultRifle(float speed, float range, String path, List<Bullet> bullets) {
        super(10000, 0.3f, 10, 0.5f, 15);
        this.speed = speed;
        this.range = range;
        this.bullets = bullets;

        this.texture = new Texture(path);
    }

    @Override
    public void attack(Attacker attacker, float originX, float originY, float targetX, float targetY, AttackType type) {
        if(!canAttack()) return;

        switch (type){
            case SHOT:
                resetBulletCooldown();
                Bullet normal = new Bullet(originX, originY, targetX, targetY, bulletDamage, speed, texture, range);
                bullets.add(normal);
                AudioManger.playRifleShot();
                break;

            case MELEE:
                resetMeleeCooldown();

        }
    }

    public void dispose(){
        texture.dispose();
    }
}

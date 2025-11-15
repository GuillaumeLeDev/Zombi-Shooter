package com.mygdx.zombieshooter.entities.weapon;

import com.badlogic.gdx.graphics.Texture;
import com.mygdx.zombieshooter.entities.Bullet;
import com.mygdx.zombieshooter.entities.Weapon;
import com.mygdx.zombieshooter.entities.enums.AttackType;
import com.mygdx.zombieshooter.entities.interfaces.Attacker;

import java.util.List;

public class BatonMagique extends Weapon {

    private float speed;
    private float range;
    private Texture texture;
    private final List<Bullet> bullets;

    public BatonMagique(float speed, float range, String path, List<Bullet> bullets) {
        super(50, 0.3f, 20, 0.5f, 15);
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
                break;

            //Ajouter si on veut mettre des attaques special tt ça
                /*case SPECIAL:
                Bullet special = new Bullet(originX, originY, targetX, targetY, damage, speed, texture, range);
                bullets.add(special);
                break;*/
        }
    }

    public void dispose(){
        texture.dispose();
    }
}

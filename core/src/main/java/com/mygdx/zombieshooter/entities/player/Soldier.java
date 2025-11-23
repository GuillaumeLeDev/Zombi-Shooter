package com.mygdx.zombieshooter.entities.player;

import com.mygdx.zombieshooter.entities.Bullet;
import com.mygdx.zombieshooter.entities.Player;
import com.mygdx.zombieshooter.entities.enums.State;
import com.mygdx.zombieshooter.entities.weapon.AssaultRifle;
import com.mygdx.zombieshooter.ui.AudioManger;

import java.util.ArrayList;
import java.util.List;

public class Soldier extends Player {

    private final List<Bullet> bullets;

    public Soldier() {
        super(100, 100, "Soldier_1/Idle.png", 7, 200, 60, 128, 128);

        bullets = new ArrayList<>();

        this.setWeapon(new AssaultRifle(400f, 600f, "bullet.png", bullets));
    }

    @Override
    protected void onStateChanged(State majState){

        switch (majState) {
            case IDLE:
                loadSheet("Soldier_1/Idle.png", 7);
                AudioManger.playPlayerBreath();
                break;

            case RUN:
                loadSheet("Soldier_1/Run.png", 8);
                break;

            case MELEE:
                loadSheet("Soldier_1/Attack.png", 3);
                break;

            case HURT:
                loadSheet("Soldier_1/Hurt.png", 3);
                AudioManger.playPlayerHurt();
                break;

            case DEAD:
                loadSheet("Soldier_1/Dead.png", 4);
                break;

            case RELOAD:
                loadSheet("Soldier_1/Recharge.png",13);
                break;

            case SHOT:
                loadSheet("Soldier_1/Shot_2.png", 4);
                break;

            case WALK:
                loadSheet("Soldier_1/Walk.png", 7);
                break;
        }
    }
}

package com.mygdx.zombieshooter.entities.enemy;

import com.mygdx.zombieshooter.entities.Enemy;
import com.mygdx.zombieshooter.entities.enums.State;
import com.mygdx.zombieshooter.ui.AudioManger;

public class ZombieWild extends Enemy {
    public ZombieWild(float x, float y) {
        super(x, y, "WildZombie/Eating.png", 11, 100, 100f, 1f, 20, 30, 20, 96, 96);
    }

    @Override
    protected void onStateChanged(State majState){

        switch (majState) {
            case IDLE:
                loadSheet("WildZombie/Eating.png", 11);
                AudioManger.playZombieIDLE();
                break;

            case RUN:
                loadSheet("WildZombie/Run.png", 8);
                AudioManger.playZombieRun();
                break;

            case MELEE:
                loadSheet("WildZombie/Attack_1.png", 4);
                AudioManger.playZombieAttack();
                break;

            case HURT:
                loadSheet("WildZombie/Hurt.png", 5);
                AudioManger.playZombieHurt();
                break;

            case DEAD:
                loadSheet("WildZombie/Dead.png", 5);
                AudioManger.playZombieDeath();
                break;

            case SPECIAL:
                loadSheet("WildZombie/Jump.png",6);
                break;
        }
    }
}

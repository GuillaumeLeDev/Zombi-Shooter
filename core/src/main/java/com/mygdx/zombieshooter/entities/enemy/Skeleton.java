package com.mygdx.zombieshooter.entities.enemy;

import com.mygdx.zombieshooter.entities.Enemy;
import com.mygdx.zombieshooter.entities.enums.State;

public class Skeleton extends Enemy {
    public Skeleton(float x, float y) {
        super(x, y, "Skeleton/Idle.png",7 , 250, 30f, 0.5f, 80, 300, 5, 128, 128);
    }
    @Override
    protected void onStateChanged(State majState){

        switch (majState) {
            case IDLE:
                loadSheet("Skeleton/Idle.png", 7);
                break;

            case RUN:
                loadSheet("Skeleton/Walk.png", 7);
                break;

            case MELEE:
                loadSheet("Skeleton/Attack_1.png", 4);
                break;

            case HURT:
                loadSheet("Skeleton/Hurt.png", 3);
                break;

            case DEAD:
                loadSheet("Skeleton/Dead.png", 5);
                break;

            case SPECIAL:
                loadSheet("Skeleton/Attack_2.png",4);
                break;
        }
    }
}

package com.mygdx.zombieshooter.entities.enemy;

import com.mygdx.zombieshooter.entities.Enemy;
import com.mygdx.zombieshooter.entities.enums.State;

public class Yokai extends Enemy {
    public Yokai(float x, float y) {
        super(x, y, "Yokai/Idle.png", 5, 300, 50f, 0.5f, 70, 300, 10, 128, 128);
    }
    @Override
    protected void onStateChanged(State majState){

        switch (majState) {
            case IDLE:
                loadSheet("Yokai/Idle.png", 5);
                break;

            case RUN:
                loadSheet("Yokai/Run.png", 7);
                break;

            case MELEE:
                loadSheet("Yokai/Attack_3.png", 4);
                break;

            case HURT:
                loadSheet("Yokai/Hurt.png", 3);
                break;

            case DEAD:
                loadSheet("Yokai/Dead.png", 5);
                break;

            case SPECIAL:
                loadSheet("Yokai/Attack_1.png",4);
                break;
        }
    }
}

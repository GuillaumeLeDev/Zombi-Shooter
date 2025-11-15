package com.mygdx.zombieshooter.entities.enemy;

import com.mygdx.zombieshooter.entities.Enemy;
import com.mygdx.zombieshooter.entities.enums.State;

public class ZombieE extends Enemy {
    public ZombieE(float x, float y) {
        super(x, y, "Homeless_1/Idle_2.png", 11, 100, 40f, 1f, 1, 50, 15);
    }

    @Override
    protected void onStateChanged(State majState){

        switch (majState) {
            case IDLE:
                loadSheet("Homeless_1/Idle_2.png", 11);
                break;

            case RUN:
                loadSheet("Homeless_1/Run.png", 8);
                break;

            case MELEE:
                loadSheet("Homeless_1/Special.png", 13);
                break;

            case HURT:
                loadSheet("Homeless_1/Hurt.png", 3);
                break;

            case DEAD:
                loadSheet("Homeless_1/Dead.png", 4);
                break;

            case SPECIAL:
                loadSheet("Homeless_1/Special.png",13);
                break;
        }
    }
}

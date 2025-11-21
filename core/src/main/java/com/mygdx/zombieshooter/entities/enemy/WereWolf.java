package com.mygdx.zombieshooter.entities.enemy;

import com.mygdx.zombieshooter.entities.Enemy;
import com.mygdx.zombieshooter.entities.enums.State;
import com.mygdx.zombieshooter.ui.AudioManger;

public class WereWolf extends Enemy {
    public WereWolf(float x, float y) {
        super(x, y, "WereWolf_1/Idle.png", 8, 200, 100f, 0.2f, 30, 100, 15, 128, 128);
    }

    @Override
    protected void onStateChanged(State majState){

        switch (majState) {
            case IDLE:
                loadSheet("WereWolf_1/Idle.png", 8);
                break;

            case RUN:
                loadSheet("WereWolf_1/Run.png", 9);
                break;

            case MELEE:
                loadSheet("WereWolf_1/Attack_2.png", 4);
                break;

            case HURT:
                loadSheet("WereWolf_1/Hurt.png", 2);
                break;

            case DEAD:
                loadSheet("WereWolf_1/Dead.png", 2);
                break;

            case SPECIAL:
                loadSheet("WereWolf_1/Jump.png",11);
                break;
        }
    }
}

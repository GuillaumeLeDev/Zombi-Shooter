package com.mygdx.zombieshooter.entities.enemy;

import com.mygdx.zombieshooter.entities.Enemy;
import com.mygdx.zombieshooter.entities.enums.State;
import com.mygdx.zombieshooter.ui.AudioManger;

import javax.swing.*;

public class SDF extends Enemy {
    public SDF(float x, float y) {
        super(x, y, "Homeless_1/Idle_2.png", 11, 1, 40f, 1f, 30, 50, 15, 128, 128);
    }

    @Override
    protected void onStateChanged(State majState){

        switch (majState) {
            case IDLE:
                loadSheet("Homeless_1/Idle_2.png", 11);
                AudioManger.playSdfIDLE();
                break;

            case RUN:
                loadSheet("Homeless_1/Run.png", 8);
                AudioManger.playSdfRun();
                break;

            case MELEE:
                loadSheet("Homeless_1/Special.png", 13);
                AudioManger.playSdfAttack();
                break;

            case HURT:
                loadSheet("Homeless_1/Hurt.png", 3);
                AudioManger.playSdfHurt();
                break;

            case DEAD:
                loadSheet("Homeless_1/Dead.png", 4);
                AudioManger.playSdfDead();
                break;

            case SPECIAL:
                loadSheet("Homeless_1/Special.png",13);
                break;
        }
    }
}

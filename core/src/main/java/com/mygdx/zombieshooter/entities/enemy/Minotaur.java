package com.mygdx.zombieshooter.entities.enemy;

import com.mygdx.zombieshooter.entities.Enemy;
import com.mygdx.zombieshooter.entities.enums.State;

public class Minotaur extends Enemy {
    public Minotaur(float x, float y) {
        super(x, y, "Minotaur/Idle.png",10 , 250, 30f, 0.5f, 80, 300, 5, 128, 128);
    }
    @Override
    protected void onStateChanged(State majState){

        switch (majState) {
            case IDLE:
                loadSheet("Minotaur/Idle.png", 10);
                break;

            case RUN:
                loadSheet("Minotaur/Walk.png", 12);
                break;

            case MELEE:
                loadSheet("Minotaur/Attack.png", 5);
                break;

            case HURT:
                loadSheet("Minotaur/Hurt.png", 3);
                break;

            case DEAD:
                loadSheet("Minotaur/Dead.png", 5);
                break;

            case SPECIAL:
                loadSheet("Minotaur/Attack_1.png",5);
                break;
        }
    }
}

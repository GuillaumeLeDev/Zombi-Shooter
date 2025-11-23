package com.mygdx.zombieshooter.entities.player;

import com.mygdx.zombieshooter.entities.Player;
import com.mygdx.zombieshooter.entities.enums.State;
import com.mygdx.zombieshooter.ui.AudioManger;

public class Joueur1 extends Player {
    public Joueur1() {
        super(100, 100, "Gangsters_1/Idle_2.png", 10, 100000, 100, 128, 128);
    }

    protected void onStateChanged(State majState){

        switch (majState) {
            case IDLE:
                loadSheet("Gangsters_1/Idle_2.png", 10);
                AudioManger.playPlayerBreath();
                break;

            case RUN:
                loadSheet("Gangsters_1/Run.png", 10);
                break;

            case MELEE:
                loadSheet("Gangsters_1/Attack_1.png", 3);
                break;

            case HURT:
                loadSheet("Gangsters_1/Hurt.png", 5);
                AudioManger.playPlayerHurt();
                break;

            case DEAD:
                loadSheet("Gangsters_1/Dead.png", 5);
                break;

            case RELOAD:
                loadSheet("Gangsters_1/Recharge.png",17);
                break;

            case SHOT:
                loadSheet("Gangsters_1/Shot.png", 4);
                break;
        }
    }
}

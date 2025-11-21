package com.mygdx.zombieshooter.entities.enemy;

import com.mygdx.zombieshooter.entities.Enemy;
import com.mygdx.zombieshooter.entities.enums.State;

public class Car extends Enemy {
    public Car(float x, float y) {
        super(x, y, "Jeep_1/Idle.png", 4, 300, 50f, 0.5f, 70, 300, 10, 192, 192);
    }
    @Override
    protected void onStateChanged(State majState){

        switch (majState) {
            case IDLE:
                loadSheet("Jeep_1/Idle.png", 4);
                break;

            case RUN:
                loadSheet("Jeep_1/Ride.png", 8);
                break;

            case MELEE:
                loadSheet("Jeep_1/Headlight.png", 3);
                break;

            case HURT:
                loadSheet("Jeep_1/Damage.png", 3);
                break;

            case DEAD:
                loadSheet("Jeep_1/Destroyed.png", 11);
                break;

            case SPECIAL:
                loadSheet("Jeep_1/Trunk.png",6);
                break;
        }
    }
}

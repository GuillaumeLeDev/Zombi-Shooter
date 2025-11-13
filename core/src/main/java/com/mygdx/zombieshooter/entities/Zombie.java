package com.mygdx.zombieshooter.entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.mygdx.zombieshooter.entities.enums.State;

import java.util.Arrays;

public class Zombie extends Enemy{



    public Zombie(float x, float y) {
        super(x,y,"zombie_walk.png",100,40f,1,4,10,32,50);
        setState(super.getState());
    }
    //Construct suivi du joueur
    public void update(float delta, float playerX, float playerY) {
        super.update(delta, playerX, playerY);

        if (!isAlive()) return;

        float dx = playerX - getX();
        float dy = playerY - getY();
        float dist = (float) Math.sqrt(dx*dx + dy*dy);

        if (dist > 1){
            x += (dx / dist) * speed * delta;
            y += (dy / dist) * speed * delta;

            if (Math.abs(dx) > Math.abs(dy)) {
                direction = (dx > 0) ? "right" : "left";}
        }



        if (dist > 1f) {
            setState(com.mygdx.zombieshooter.entities.enums.State.RUN);
        } else {
            setState(com.mygdx.zombieshooter.entities.enums.State.IDLE);
        }
    }



}

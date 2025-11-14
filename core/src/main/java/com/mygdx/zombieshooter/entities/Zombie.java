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

}

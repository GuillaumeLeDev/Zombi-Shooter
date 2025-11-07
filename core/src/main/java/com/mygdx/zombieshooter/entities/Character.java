package com.mygdx.zombieshooter.entities;

import com.badlogic.gdx.Graphics;

public abstract class Character {
    int x, y;
    boolean isAlive = true;

    public Character(){
        this.x = x;
        this.y = y;
        this.isAlive = isAlive;
    }

    public void draw(Graphics g){
    }

    public void takeDamage(){
    }

    public void update(){

    }
}

package com.mygdx.zombieshooter.entities.interfaces;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.mygdx.zombieshooter.entities.enums.State;

public interface Character {
    void render(SpriteBatch batch);
    boolean isAlive();
    void takeDamage(int dmg);
    int getDamage();
    int getHealth();
    float getX();
    float getY();
    State getState();
    void setState(State majState);
    void dispose();
    void loadSheet(String path, int nbSprite);
    boolean onMove();
    boolean isAttack();

}

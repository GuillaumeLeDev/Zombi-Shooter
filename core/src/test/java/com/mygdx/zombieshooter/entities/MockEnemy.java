package com.mygdx.zombieshooter.entities;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.mygdx.zombieshooter.entities.enums.State;

public class MockEnemy extends Enemy {

    public MockEnemy(float x, float y) {

        super(x, y, "null.png", 4,
            100,
            20,
            1,
            30,
            20,
            50,
            32, 32);


        TextureRegion fakeRegion = new TextureRegion();
        Animation<TextureRegion> fakeAnim = new Animation<>(0.1f, fakeRegion);


        this.walkLeft = fakeAnim;
        this.walkRight = fakeAnim;
    }



    @Override
    protected void onStateChanged(State newState) {

    }

    @Override
    public void loadSheet(String path, int sprites) {

    }
}

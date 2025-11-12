package com.mygdx.zombieshooter;
import com.badlogic.gdx.Game;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.mygdx.zombieshooter.screens.MainMenuScreen;

import java.util.regex.MatchResult;

public class Main extends Game {


    public SpriteBatch batch;

    @Override
    public void create() {
        setScreen((Screen) new MainMenuScreen(this));
        batch = new SpriteBatch();

    }

    @Override
    public void render() {
        super.render();
    }

    @Override
    public void dispose() {
        if (getScreen() != null) {
            getScreen().dispose();
        }
    }
}

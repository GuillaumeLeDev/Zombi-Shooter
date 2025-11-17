package com.mygdx.zombieshooter;
import com.badlogic.gdx.Game;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.mygdx.zombieshooter.screens.MainMenuScreen;
import com.mygdx.zombieshooter.ui.AudioManger;

import java.util.regex.MatchResult;

public class Main extends Game {
    public SpriteBatch batch;

    @Override
    public void create() {
        batch = new SpriteBatch();
        setScreen((Screen) new MainMenuScreen(this));
        batch = new SpriteBatch();
        AudioManger.init();

    }

    @Override
    public void render() {
        super.render();
    }

    @Override
    public void dispose() {
        batch.dispose();
        if (getScreen() != null) {
            getScreen().dispose();
        }
        AudioManger.dispose();
    }
}

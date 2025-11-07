package com.mygdx.zombieshooter;
import com.badlogic.gdx.Game;

import com.badlogic.gdx.Screen;
import com.mygdx.zombieshooter.screens.MainMenuScreen;

public class Main extends Game {

    @Override
    public void create() {
        setScreen((Screen) new MainMenuScreen(this));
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

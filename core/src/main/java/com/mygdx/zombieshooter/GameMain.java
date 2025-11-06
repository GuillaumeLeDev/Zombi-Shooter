package com.mygdx.zombieshooter;
import com.badlogic.gdx.Game;

import com.badlogic.gdx.Screen;
import com.mygdx.zombieshooter.screens.MainMenuScreen;

public class GameMain extends Game {

    @Override
    public void create() {
        setScreen((Screen) new MainMenuScreen(this));
    }
}

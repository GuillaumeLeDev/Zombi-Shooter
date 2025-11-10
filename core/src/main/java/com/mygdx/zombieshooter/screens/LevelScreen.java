package com.mygdx.zombieshooter.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.mygdx.zombieshooter.Main;
import com.mygdx.zombieshooter.ui.HUD;
import com.mygdx.zombieshooter.world.GameMap;

public class LevelScreen implements Screen {
    private final Main game;
    private final SpriteBatch batch;
    private final HUD hud;
    private GameMap map;

    public LevelScreen(Main game) {
        this.game = game;
        this.batch = new SpriteBatch();
        hud = new HUD(game.batch);

        map = new GameMap();
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        map.render();

        // Display HUD
        game.batch.setProjectionMatrix(hud.getStage().getCamera().combined);
        hud.render();

        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            game.setScreen(new MainMenuScreen(game));
            dispose();
        }
    }

    @Override
    public void resize(int width, int height) {

    }

    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void hide() {
    }

    @Override
    public void dispose() {
        map.dispose();
        batch.dispose();
    }
}

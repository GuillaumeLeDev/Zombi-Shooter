package com.mygdx.zombieshooter.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.mygdx.zombieshooter.world.GameMap;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import com.mygdx.zombieshooter.Main;
import com.mygdx.zombieshooter.entities.Player;
import com.mygdx.zombieshooter.entities.Zombie;
import com.mygdx.zombieshooter.logic.ZombieSpawner;
import com.mygdx.zombieshooter.ui.HUD;

public class PlayScreen implements Screen {
    private final Main game;
    protected final SpriteBatch batch;
    private final HUD hud;
    private final GameMap map;
    private final Player player;
    private final ZombieSpawner ZombieSpawner;

    public PlayScreen(Main game) {
        this.game = game;
        this.batch = new SpriteBatch();
        map = new GameMap();
        hud = new HUD(game.batch);
        ZombieSpawner = new ZombieSpawner();
        player = new Player(100, 100, "Gangsters_1/Idle_2.png", 10);
    }

    @Override
    public void show() {
    }


    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        player.update(delta, map.getCamera(), map);
        ZombieSpawner.update(delta);

        // Follow player with camera
        map.update(player.getX(), player.getY());

        map.render();

        //Render zombies
        game.batch.setProjectionMatrix(map.getCamera().combined);
        game.batch.begin();
        player.render(game.batch);
        for (Zombie z : ZombieSpawner.getZombies()) {
            z.render(game.batch);
        }
        game.batch.end();


        game.batch.setProjectionMatrix(hud.getStage().getCamera().combined);
        hud.render();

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
    }
}

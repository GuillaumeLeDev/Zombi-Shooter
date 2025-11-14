package com.mygdx.zombieshooter.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.mygdx.zombieshooter.entities.*;
import com.mygdx.zombieshooter.entities.player.Joueur1;
import com.mygdx.zombieshooter.entities.weapon.AssaultRifle;
import com.mygdx.zombieshooter.entities.weapon.BatonMagique;
import com.mygdx.zombieshooter.world.GameMap;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import com.mygdx.zombieshooter.Main;
import com.mygdx.zombieshooter.logic.ZombieSpawner;
import com.mygdx.zombieshooter.ui.HUD;

import java.util.ArrayList;
import java.util.List;


public class PlayScreen implements Screen {
    private final Main game;
    protected final SpriteBatch batch;
    private final HUD hud;
    private final GameMap map;
    private final Player player;
    private final ZombieSpawner ZombieSpawner;

    private final List<Bullet> bullets;
    private AssaultRifle assaultRifle;
    private BatonMagique batonMagique;

    public PlayScreen(Main game) {
        this.game = game;

        this.batch = new SpriteBatch();
        map = new GameMap();
        hud = new HUD(game.batch);
        ZombieSpawner = new ZombieSpawner();
        player = new Joueur1();
        bullets = new ArrayList<>();

        assaultRifle = new AssaultRifle(500f, 600f, "bullet.png", bullets);
        batonMagique = new BatonMagique(300f, 400f, "boule_magique.png", bullets);
        player.setWeapon(batonMagique);
    }

    @Override
    public void show() {
    }


    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        player.update(delta, map.getCamera(), map);

        for (int i = bullets.size() - 1; i >= 0; i--) {
            Bullet b = bullets.get(i);
            b.update(delta);
            if (!b.isActive()) {
                bullets.remove(i);
            }
        }

        ZombieSpawner.update(delta);

        game.batch.setProjectionMatrix(map.getCamera().combined);
        map.render();

        game.batch.begin();

        player.render(game.batch);

        for (Enemy z : ZombieSpawner.getZombies()) {
            z.render(game.batch);
        }

        for (Bullet b : bullets) {
            b.render(game.batch);
        }

        game.batch.end();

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
        hud.dispose();

        if(assaultRifle !=null){
            assaultRifle.dispose();
        }
    }

    public GameMap getMap(){
        return map;
    }
}

package com.mygdx.zombieshooter.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;

//Import pour Tiled

import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;

import com.mygdx.zombieshooter.Main;

public class LevelScreen implements Screen {
    private final Main game;

    // Variables nécessaire pour Tiled
    private OrthographicCamera camera;
    private TiledMap map;
    private OrthogonalTiledMapRenderer renderer;
    // Mettre tous les calques
    private MapLayer solLayer;
    private MapLayer murLayer;

    public LevelScreen(Main game) {
        this.game = game;

        // Camera
        camera = new OrthographicCamera();
        camera.setToOrtho(false, 800, 640);
        camera.update();

        //Map Chargée
        map = new TmxMapLoader().load("map16x16.tmx");

        // Taille de la map 32*32px par tuiles et 20*25 tuiles
        renderer = new OrthogonalTiledMapRenderer(map);

        // Récupérer les Calques / layers
        solLayer = map.getLayers().get("sol");
        murLayer = map.getLayers().get("mur");


    }

    @Override
    public void show() {
    }

    @Override
    public void render(float delta) {
        //Recharger
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        camera.update();
        renderer.setView(camera);

        // Affichage de la map
        renderer.render();

        // Bouton retour menu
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
        renderer.dispose();
        map.dispose();
    }
}

package com.mygdx.zombieshooter.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;

//Import pour Tiled

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapProperties;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;

import com.badlogic.gdx.math.Vector2;
import com.mygdx.zombieshooter.Main;
import com.mygdx.zombieshooter.entities.Zombie;
import com.mygdx.zombieshooter.logic.ZombieSpawner;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static com.badlogic.gdx.math.MathUtils.random;

public class PlayScreen implements Screen {
    private final Main game;

    // Variables nécessaire pour Tiled
    private final OrthographicCamera camera;
    private TiledMap map;
    private final OrthogonalTiledMapRenderer renderer;

    private float largeurMax;
    private float hauteurMax;


    // Mettre tous les calques
    private MapLayer solLayer;
    private MapLayer murLayer;

    //Variable Zombies
    private final ZombieSpawner ZombieSpawner;

//    private Random random = new Random();

    public PlayScreen(Main game) {
        this.game = game;

        // Camera
        camera = new OrthographicCamera();
        camera.setToOrtho(false, 800, 640);
        camera.update();

        //Map Chargée
       // map = new TmxMapLoader().load("map16x16.tmx");

        //Récupère les proriétées de la map
        MapProperties properties = map.getProperties();

        //Détermine les limites de la map avec Tiled
        int mapWidth = properties.get("width", Integer.class);
        int mapHeight = properties.get("height", Integer.class);
        int tileWidth = properties.get("tilewidth", Integer.class);
        int tileHeight = properties.get("tileheight", Integer.class);

        largeurMax = mapWidth * tileWidth;
        hauteurMax = mapHeight * tileHeight;


        // Taille de la map 32*32px par tuiles et 20*25 tuiles
        renderer = new OrthogonalTiledMapRenderer(map);

        // Récupérer les Calques / layers
        solLayer = map.getLayers().get("sol");
        murLayer = map.getLayers().get("mur");

        ZombieSpawner = new ZombieSpawner();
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

        // ---  ---
        ZombieSpawner.update(delta);


        // Affiche Zombies
        game.batch.begin();
        for (Zombie z : ZombieSpawner.getZombies()) {
            z.render((SpriteBatch) game.batch);
        }
        game.batch.end();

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

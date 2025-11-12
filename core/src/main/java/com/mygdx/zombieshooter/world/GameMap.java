package com.mygdx.zombieshooter.world;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Intersector;
import com.badlogic.gdx.math.Rectangle;

import java.util.ArrayList;
import java.util.List;

public class GameMap {
    private final TiledMap map;
    private final OrthogonalTiledMapRenderer renderer;
    private final OrthographicCamera camera;

    // Stocker les rectangles de collision dans un tableau
    private final List<Rectangle> collisionRects = new ArrayList<>();

    public GameMap() {
        map = new TmxMapLoader().load("maps/map_avec_collisions.tmx");
        renderer = new OrthogonalTiledMapRenderer(map);
        camera = new OrthographicCamera();
        camera.setToOrtho(false, 30 * 16, 20 * 16);
    }

    public void update(float playerX, float playerY) {
        camera.position.set(playerX, playerY, 0);
        camera.update();
    }

    public void render() {
        renderer.setView(camera);
        renderer.render();
    }

    public OrthographicCamera getCamera() {
        return camera;
    }

    public void dispose() {
        map.dispose();
        renderer.dispose();
    }
}

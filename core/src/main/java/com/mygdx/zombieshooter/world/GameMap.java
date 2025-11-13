package com.mygdx.zombieshooter.world;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.maps.MapProperties;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

public class GameMap {
    private static final float WORLD_WIDTH  = 30f * 16f;
    private static final float WORLD_HEIGHT = 20f * 16f;

    private final TiledMap map;
    private final OrthogonalTiledMapRenderer renderer;
    private final OrthographicCamera camera;
    private final Viewport viewport;

    private final float mapWidth;
    private final float mapHeight;

    public GameMap() {
        map = new TmxMapLoader().load("maps/map_avec_collisions.tmx");

        float unitScale = 1f;
        renderer = new OrthogonalTiledMapRenderer(map, unitScale);

        MapProperties p = map.getProperties();
        int tilesX = p.get("width", Integer.class);
        int tilesY = p.get("height", Integer.class);
        int tileW  = p.get("tilewidth", Integer.class);
        int tileH  = p.get("tileheight", Integer.class);

        mapWidth  = tilesX * tileW * unitScale;
        mapHeight = tilesY * tileH * unitScale;

        camera = new OrthographicCamera();
        camera.setToOrtho(false, mapWidth, mapHeight);

        viewport = new FitViewport(mapWidth, mapHeight, camera);
    }

    public void update(float playerX, float playerY) {
        camera.position.set(playerX, playerY, 0);
        clampCameraToMap();
        camera.update();
    }

    public void render() {
        renderer.setView(camera);
        renderer.render();
    }

    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    public OrthographicCamera getCamera() { return camera; }
    public Viewport getViewport() { return viewport; }

    public void dispose() {
        renderer.dispose();
        map.dispose();
    }

    private void clampCameraToMap() {
        float halfW = camera.viewportWidth  * 0.5f * camera.zoom;
        float halfH = camera.viewportHeight * 0.5f * camera.zoom;

        camera.position.x = MathUtils.clamp(camera.position.x, halfW, mapWidth  - halfW);
        camera.position.y = MathUtils.clamp(camera.position.y, halfH, mapHeight - halfH);
    }

}

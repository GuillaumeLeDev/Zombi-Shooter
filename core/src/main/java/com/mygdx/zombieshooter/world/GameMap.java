package com.mygdx.zombieshooter.world;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.MapProperties;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import java.util.ArrayList;
import java.util.List;

public class GameMap {
    private final TiledMap map;
    private final OrthogonalTiledMapRenderer renderer;
    private final OrthographicCamera camera;
    private final Viewport viewport;

    private final float mapWidth;
    private final float mapHeight;

    // rectangles de collision
    private final List<Rectangle> collisionRects = new ArrayList<>();

    public GameMap() {
        map = new TmxMapLoader().load("maps/map_with_collision.tmx");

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

        loadCollisionRects("Collisions");
    }

    private void loadCollisionRects(String layerName) {
        MapLayer layer = map.getLayers().get(layerName);

        for (MapObject obj : layer.getObjects()) {
            if (obj instanceof RectangleMapObject) {
                Rectangle r = ((RectangleMapObject) obj).getRectangle();
                collisionRects.add(new Rectangle(r));
            }
        }
        System.out.println("✔ Collisions chargées : " + collisionRects.size());
    }

    // Stop on rectangles collisions
    public void moveWithCollisions(Rectangle hitbox, float dx, float dy) {
        // Move on X
        hitbox.x += dx;
        for (Rectangle r : collisionRects) {
            if (hitbox.overlaps(r)) {
                if (dx > 0) hitbox.x = r.x - hitbox.width;
                else if (dx < 0) hitbox.x = r.x + r.width;
            }
        }

        // Move on Y
        hitbox.y += dy;
        for (Rectangle r : collisionRects) {
            if (hitbox.overlaps(r)) {
                if (dy > 0) hitbox.y = r.y - hitbox.height;
                else if (dy < 0) hitbox.y = r.y + r.height;
            }
        }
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

    private void clampCameraToMap() {
        float halfW = camera.viewportWidth  * 0.5f * camera.zoom;
        float halfH = camera.viewportHeight * 0.5f * camera.zoom;
        camera.position.x = MathUtils.clamp(camera.position.x, halfW, mapWidth  - halfW);
        camera.position.y = MathUtils.clamp(camera.position.y, halfH, mapHeight - halfH);
    }

    public OrthographicCamera getCamera() { return camera; }
    public Viewport getViewport() { return viewport; }

    public java.util.List<Rectangle> getCollisionRects() { return collisionRects; }

    public void dispose() {
        renderer.dispose();
        map.dispose();
    }
}

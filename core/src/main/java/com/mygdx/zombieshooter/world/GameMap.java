package com.mygdx.zombieshooter.world;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.MapProperties;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

import java.util.ArrayList;
import java.util.List;

public class GameMap {
    private final TiledMap map;
    private final OrthogonalTiledMapRenderer renderer;
    private final OrthographicCamera camera;

    final List<Rectangle> collisionRects = new ArrayList<>();

    public String enemyType;
    public int enemyCount;

    public GameMap(String path) {
        map = new TmxMapLoader().load(path);

        // Enemies type and count depends on map
        MapProperties props = map.getProperties();

        enemyType = props.get("enemyType", String.class);
        enemyCount = props.get("enemyCount", Integer.class);

        float unitScale = 1f;
        renderer = new OrthogonalTiledMapRenderer(map, unitScale);

        MapProperties p = map.getProperties();
        int tilesX = p.get("width", Integer.class);
        int tilesY = p.get("height", Integer.class);
        int tileW  = p.get("tilewidth", Integer.class);
        int tileH  = p.get("tileheight", Integer.class);

        float mapWidth = tilesX * tileW * unitScale;
        float mapHeight = tilesY * tileH * unitScale;

        camera = new OrthographicCamera();
        camera.setToOrtho(false, mapWidth, mapHeight);

        Viewport viewport = new FitViewport(mapWidth, mapHeight, camera);

        loadCollisionRects();
    }

    public void mapHitbox(ShapeRenderer shapeRenderer) {
        for (Rectangle r : collisionRects) {
            shapeRenderer.rect(r.x, r.y, r.width, r.height);
        }
    }

    // Detect objects
    public void loadCollisionRects() {
        MapLayer layer = map.getLayers().get("Collisions");
        for (MapObject obj : layer.getObjects()) {
            if (obj instanceof RectangleMapObject) {
                Rectangle r = ((RectangleMapObject) obj).getRectangle();
                collisionRects.add(new Rectangle(r));
            }
        }
    }

    public void moveWithCollisions(Rectangle hitbox, float dx, float dy) {
        hitbox.x += dx;
        for (Rectangle r : collisionRects) {
            if (hitbox.overlaps(r)) {
                if (dx > 0) hitbox.x = r.x - hitbox.width;
                else if (dx < 0) hitbox.x = r.x + r.width;
            }
        }
        hitbox.y += dy;
        for (Rectangle r : collisionRects) {
            if (hitbox.overlaps(r)) {
                if (dy > 0) hitbox.y = r.y - hitbox.height;
                else if (dy < 0) hitbox.y = r.y + r.height;
            }
        }
    }

    public void render() {
        renderer.setView(camera);
        renderer.render();
    }

    public OrthographicCamera getCamera() { return camera; }

    public void dispose() {
        renderer.dispose();
        map.dispose();
    }

}

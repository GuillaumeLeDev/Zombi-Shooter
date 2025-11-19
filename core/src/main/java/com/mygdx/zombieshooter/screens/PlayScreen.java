package com.mygdx.zombieshooter.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.math.Rectangle;
import com.mygdx.zombieshooter.entities.*;
import com.mygdx.zombieshooter.entities.player.Samourai;
import com.mygdx.zombieshooter.entities.player.Soldier;
import com.mygdx.zombieshooter.entities.weapon.AssaultRifle;
import com.mygdx.zombieshooter.entities.weapon.Katana;
import com.mygdx.zombieshooter.ui.TransitionManager;
import com.mygdx.zombieshooter.world.GameMap;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.graphics.Cursor.SystemCursor;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import com.mygdx.zombieshooter.Main;
import com.mygdx.zombieshooter.entities.Player;
import com.mygdx.zombieshooter.entities.Enemy;
import com.mygdx.zombieshooter.logic.ZombieSpawner;
import com.mygdx.zombieshooter.ui.HUD;

import java.util.ArrayList;
import java.util.List;

public class PlayScreen implements Screen {
    private final Main game;
    protected final SpriteBatch batch;
    private final HUD hud;
    private GameMap map;
    private final ZombieSpawner ZombieSpawner;
    private final List<Bullet> bullets;
    private final AssaultRifle assaultRifle;
    private int score;
    private final ShapeRenderer debugRenderer;
    private final Player player;
    private Cursor crosshair;

    // Fader pour changement de map
    private final TransitionManager transitionManager;
    private boolean mapChanged = false;
    private int currentMap = 0;
    private final String[] maps = {
        "maps/map_with_collision.tmx",
        "maps/map_WereWolf.tmx",
        "maps/map_with_collision.tmx",
        "maps/map_WereWolf.tmx",
    };

    public PlayScreen(Main game, String path) {
        this.game = game;
        this.batch = new SpriteBatch();

        map = new GameMap(path);
        hud = new HUD(game.batch);
        player = new Soldier();

        // Spawn enemies depends on map
        ZombieSpawner = new ZombieSpawner();
        for (int i = 0; i < map.enemyCount; i++) {
            ZombieSpawner.spawnEnemy(map.enemyType);
        }

        bullets = new ArrayList<>();

        assaultRifle = new AssaultRifle(400f, 600f, "bullet.png", bullets);
        player.setWeapon(assaultRifle);
        hud.setHealth(player.getHealth());

        transitionManager = new TransitionManager("images/background.png");

        debugRenderer = new ShapeRenderer();
    }

    @Override
    public void show() {
        // Target on the map
        Pixmap pixmap = new Pixmap(Gdx.files.internal("crosshair.png"));
        int X = pixmap.getWidth() / 2;
        int Y = pixmap.getHeight() / 2;
        crosshair = Gdx.graphics.newCursor(pixmap, X, Y);
        Gdx.graphics.setCursor(crosshair);
        pixmap.dispose();
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        player.update(delta, map.getCamera(), map);

        // Manage bullet position, remove if not active
        for (int i = bullets.size() - 1; i >= 0; i--) {
            Bullet b = bullets.get(i);
            b.update(delta);
            if (!b.isActive()) {
                bullets.remove(i);
            }
        }

        ZombieSpawner.update(delta);
        bulletEnemy();
        playerMeleeAttack();

        // Déplacement / attaque des zombies
        for (Enemy z : ZombieSpawner.getZombies()) {
            if (!z.isAlive()) {
                continue;
            }
            z.update(delta, player.getX(), player.getY());
            if (z.isAttack() && z.canAttack()) {
                if (z.getAttackHitbox().overlaps(player.getHitbox())) {
                    player.takeDamage(z.getDamage());
                    hud.setHealth(player.getHealth());
                    z.resetAttack();
                }
            }
        }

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

        if (!mapChanged && ZombieSpawner.isAllZombiesDead()) {
            mapChanged = true;
            changeMap();
        }

        // Pour debug des collisions
        boolean debugHitbox = false;
        if (debugHitbox) {
            debugRenderer.setProjectionMatrix(map.getCamera().combined);
            debugRenderer.begin(ShapeRenderer.ShapeType.Line);

            // Hitbox de la map
            debugRenderer.setColor(Color.YELLOW);
            map.mapHitbox(debugRenderer);

            // Hitbox enemy corps
            debugRenderer.setColor(Color.RED);
            for (Enemy z : ZombieSpawner.getZombies()) {
                if (!z.isAlive()) continue;
                com.badlogic.gdx.math.Rectangle r = z.getHitbox();
                debugRenderer.rect(r.x, r.y, r.width, r.height);
            }

            // hitbox enemy melee
            debugRenderer.setColor(Color.ORANGE);
            for (Enemy z : ZombieSpawner.getZombies()) {
                if (!z.isAlive()) continue;
                if (!z.isAttack()) continue;
                Rectangle atk = z.getAttackHitbox();
                debugRenderer.rect(atk.x, atk.y, atk.width, atk.height);
            }

            // Hitbox bukket
            debugRenderer.setColor(Color.GREEN);
            for (Bullet b : bullets) {
                if (!b.isActive()) continue;
                Rectangle r = b.getBounds();
                debugRenderer.rect(r.x, r.y, r.width, r.height);
            }

            // hitbox joueur
            debugRenderer.setColor(Color.BLUE);
            Rectangle p = player.getHitbox();
            debugRenderer.rect(p.x, p.y, p.width, p.height);

            //hitbox melee joueur
            if (player.isAttack()) {
                debugRenderer.setColor(Color.CYAN);
                Rectangle atkP = player.getAttackHitbox();
                debugRenderer.rect(atkP.x, atkP.y, atkP.width, atkP.height);
            }

            debugRenderer.end();
        }

        game.batch.setProjectionMatrix(hud.getStage().getCamera().combined);
        hud.render(delta);

        // transition fade
        transitionManager.update(delta);
        transitionManager.render(game.batch);

        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            game.setScreen(new MainMenuScreen(game));
            dispose();
        }
    }

    private void changeMap() {
        currentMap = (currentMap + 1) % maps.length;

        transitionManager.startTransition("Manche terminée", () -> {
            map.dispose();
            map = new GameMap(maps[currentMap]);

            ZombieSpawner.reset();
            for (int i = 0; i < map.enemyCount; i++) {
                ZombieSpawner.spawnEnemy(map.enemyType);
            }

            player.setPosition(100, 100);
        });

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
        Gdx.graphics.setSystemCursor(SystemCursor.Arrow);
    }

    @Override
    public void dispose() {
        map.dispose();
        batch.dispose();
        hud.dispose();

        if(assaultRifle !=null){
            assaultRifle.dispose();
        }
        debugRenderer.dispose();

        if (crosshair != null) {
            crosshair.dispose();
        }
    }

    public GameMap getMap(){
        return map;
    }

    private void bulletEnemy(){
        List<Enemy> enemies = ZombieSpawner.getZombies();

        for (int i = bullets.size() -1; i >=0; i--){
            Bullet b = bullets.get(i);
            if (!b.isActive()) continue;

            for (int j = enemies.size() -1; j>=0; j--){
                Enemy e = enemies.get(j);
                if (!e.isAlive()) continue;

                if (b.getBounds().overlaps(e.getHitbox())){
                    e.takeDamage(b.getDamage());

                    if (!e.isAlive()) {
                        score += e.getScore();
                        hud.setScore(score);
                    }
                    b.setActive(false);
                    bullets.remove(i);
                    break;
                }

            }
        }
    }

    private void playerMeleeAttack() {

        if (!player.isAttack()) return;

        if (player.isAlreadyHit()) return;

        Rectangle atk = player.getAttackHitbox();
        List<Enemy> enemies = ZombieSpawner.getZombies();

        boolean hit = false;

        for (int i = enemies.size() - 1; i >= 0; i--) {
            Enemy e = enemies.get(i);

            if (!e.isAlive()) continue;

            if (atk.overlaps(e.getHitbox())) {
                e.takeDamage(player.getWeapon().getMeleeDamage());

                if (!e.isAlive()) {
                    score += e.getScore();
                    hud.setScore(score);
                }

                hit = true;

                if (!(player instanceof Samourai)) {
                    break;
                }
            }
        }

        if (hit) {
            player.setAlreadyHit(true);
        }
    }

}

package com.mygdx.zombieshooter.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.math.Rectangle;
import com.mygdx.zombieshooter.entities.*;
import com.mygdx.zombieshooter.entities.player.Joueur1;
import com.mygdx.zombieshooter.entities.player.Samourai;
import com.mygdx.zombieshooter.entities.player.Soldier;
import com.mygdx.zombieshooter.entities.weapon.AssaultRifle;
import com.mygdx.zombieshooter.entities.weapon.Katana;
import com.mygdx.zombieshooter.entities.weapon.Thomson;
import com.mygdx.zombieshooter.ui.TransitionManager;
import com.mygdx.zombieshooter.world.GameMap;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Cursor;
import com.badlogic.gdx.graphics.Cursor.SystemCursor;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.mygdx.zombieshooter.Main;
import com.mygdx.zombieshooter.entities.Player;
import com.mygdx.zombieshooter.entities.Enemy;
import com.mygdx.zombieshooter.logic.ZombieSpawner;
import com.mygdx.zombieshooter.ui.HUD;

import java.util.ArrayList;
import java.util.List;

import com.mygdx.zombieshooter.logic.PauseMenuUi;
import com.mygdx.zombieshooter.logic.PauseMenuUi.PauseMenuListener;
import com.mygdx.zombieshooter.ui.GameOverUi;
import com.mygdx.zombieshooter.ui.GameOverUi.GameOverListener;

public class PlayScreen implements Screen, PauseMenuListener, GameOverListener {
    private boolean isDisposed = false;
    private final Main game;
    protected final SpriteBatch batch;
    private final HUD hud;
    private GameMap map;
    private final ZombieSpawner ZombieSpawner;
    private final List<Bullet> bullets;
    private  AssaultRifle assaultRifle;
    private int score;
    private final ShapeRenderer debugRenderer;
    private boolean debugHitbox = true;
    private Player player;
    private Cursor crosshair;
    private Thomson thomson;
    private Katana katana;

    //Variables pour Menu pause
    int state;
    static final int GAME_RESUME = 1;
    static final int GAME_PAUSE = 2;
    static final int GAME_OVER = 3;

    private final PauseMenuUi pauseMenu;
    private final GameOverUi gameOverMenu;
    private BitmapFont font;

    private final TransitionManager transitionManager;
    private boolean mapChanged = false;
    private int currentMap = 0;
    private final String[] maps = {
        "maps/map_with_collision.tmx",
        "maps/map_WereWolf.tmx",
        "maps/map_Indoor.tmx",
        //"maps/map_Ilot.tmx", annulé car mauvaises taille de map
        "maps/map_gothique.tmx",
        "maps/map_village.tmx",
        "maps/map_japon.tmx"



    };
    private String path;


    public PlayScreen(Main game, Player player, String path) {
        // Fader pour changement de map
        this.game = game;
        this.path = path;
        this.player = player;
        this.batch = new SpriteBatch();
        state = GAME_RESUME;
        map = new GameMap(path);
        hud = new HUD(game.batch);

        ZombieSpawner = new ZombieSpawner();

        ZombieSpawner.startWave(map.enemyType, map.enemyCount);

        bullets = new ArrayList<>();

        if (player instanceof Samourai) {
            katana = new Katana();
            player.setWeapon(katana);
        } else if (player instanceof Soldier) {
            assaultRifle = new AssaultRifle(400f, 600f, "bullet.png", bullets);
            player.setWeapon(assaultRifle);
        } else if (player instanceof Joueur1) {
            thomson = new Thomson(400f, 450f, "bullet.png", bullets);
            player.setWeapon(thomson);
        }

        debugRenderer = new ShapeRenderer();
        hud.setHealth(player.getHealth());

        transitionManager = new TransitionManager("images/background.png");

        pauseMenu = new PauseMenuUi(this);
        gameOverMenu =new GameOverUi(this);

        font = new BitmapFont();
    }

    public void update (float deltaTime) {
        if (deltaTime > 0.1f) deltaTime = 0.1f;

        switch (state) {

            case GAME_RESUME:
                updateRunning(deltaTime);
                break;
            case GAME_PAUSE:
                updatePaused();
                break;
        }
    }

    public void updatePaused(){
        pauseMenu.getStage().act(Gdx.graphics.getDeltaTime());
        if  (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            resumeGame();
        }
    }

    //Permet de pauser le jeu
    private void updateRunning(float delta) {

        if  (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            pauseGame();
            return;
        }
    // Recherche si le joueur est en vie

        if (player.getHealth() <= 0 || !player.isAlive()) {
            //change la variable state
            state = GAME_OVER;
            //Passe le jeu sur souris
            Gdx.input.setInputProcessor(gameOverMenu.getStage());
            //Basculer le curseur en "normale"
            Gdx.graphics.setSystemCursor(SystemCursor.Arrow);
            return;
        }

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

            z.update(delta, player.getX(), player.getY(), map);

            if (z.isAttack() && z.canAttack()) {
                if (z.getAttackHitbox().overlaps(player.getHitbox())) {
                    player.takeDamage(z.getDamage());
                    hud.setHealth(player.getHealth());
                    z.resetAttack();
                }
            }
        }
    }

    @Override
    public void show() {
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

        //Permet de mettre le render en pause
        update(delta);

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

        //Affichage Menu pause
        if (state == GAME_PAUSE) {
            pauseMenu.getStage().draw();
        }
        //Affichage Menu Game Over

        if (state == GAME_OVER) {

            //Récupère les propriétés de la Came HUD
            game.batch.setProjectionMatrix(hud.getStage().getCamera().combined);

            game.batch.begin();
            //grossit x2 la taille de l'écriture
            font.getData().setScale(2);
            font.setColor(Color.RED);


            float hudWidth = hud.getStage().getWidth();
            float hudHeight = hud.getStage().getHeight();


            font.draw(game.batch, "YOU ARE DEAD", hudWidth / 2f - 100, hudHeight / 2f + 100);

            game.batch.end();


            if (gameOverMenu != null && gameOverMenu.getStage() != null) {
                gameOverMenu.getStage().draw();
                gameOverMenu.getStage().act();
            }
        }

        // Pour debug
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

    }

    private void changeMap() {
        currentMap = (currentMap + 1) % maps.length;

        transitionManager.startTransition("Manche terminée", () -> {
            map.dispose();
            map = new GameMap(maps[currentMap]);

            ZombieSpawner.reset();
            ZombieSpawner.startWave(map.enemyType, map.enemyCount);

            player.setPosition(100, 100);

            if (currentMap + 1 == maps.length) {
                mapChanged = true;
            } else {
                mapChanged = false;
            }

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
        if (isDisposed) return;


        isDisposed = true;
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

        if(pauseMenu !=null){
            pauseMenu.dispose();
        }

        if (gameOverMenu != null) gameOverMenu.dispose();
        if (font != null) font.dispose();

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

    @Override
    public void onResumeClicked() {
        resumeGame();

    }

    @Override
    public void onQuitClicked() {

        Gdx.app.postRunnable(new Runnable() {
            @Override
            public void run() {
                game.setScreen(new MainMenuScreen(game));
                dispose();
            }
        });
    }

    private void pauseGame(){
        state = GAME_PAUSE;
        Gdx.input.setInputProcessor(pauseMenu.getStage());
        Gdx.graphics.setSystemCursor(SystemCursor.Arrow);
    }

    private void resumeGame(){
        state = GAME_RESUME;
        Gdx.input.setInputProcessor(null);
        Gdx.graphics.setCursor(crosshair);
    }
// Inutile je le fait pour mettre à jour le merge


}

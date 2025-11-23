package com.mygdx.zombieshooter.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.mygdx.zombieshooter.Main;
import com.mygdx.zombieshooter.entities.Player;
import com.mygdx.zombieshooter.entities.player.Joueur1;
import com.mygdx.zombieshooter.entities.player.Samourai;
import com.mygdx.zombieshooter.entities.player.Soldier;

public class MainMenuScreen implements Screen {
    private final Main game;
    private final Texture background;
    private final BitmapFont font;
    private final GlyphLayout layout;
    private final Music music;
    private Texture sheet;
    private Texture samourai;
    private Texture soldier;
    private Texture gangster;
    private Stage stage;
    private int character = 0;
    private Player player;
    private ImageButton bouton;


    public MainMenuScreen(Main game) {
        this.game = game;
        this.background = new Texture("images/background.png");
        this.font = new BitmapFont();
        font.getData().setScale(1.5f);
        this.layout = new GlyphLayout();

        this.music = Gdx.audio.newMusic(Gdx.files.internal("sound/menu_music.mp3"));
        music.setLooping(true);
        music.setVolume(0.4f);
        music.play();

        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        samourai = new Texture("Samurai/pres.png");
        soldier = new Texture("Soldier_1/pres.png");
        gangster = new Texture("Gangsters_1/pres.png");

        selectCharacter(character);

        Texture btnTexture = new Texture(Gdx.files.internal("image_passerCharacter.png"));
        TextureRegionDrawable drawable = new TextureRegionDrawable(new TextureRegion(btnTexture));
        bouton = new ImageButton(drawable);
        bouton.setSize(120, 120);
        bouton.setPosition(0, 0);

        bouton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                character ++;
                if(character >2) character = 0;
                selectCharacter(character);
            }
        });

        stage.addActor(bouton);
    }

    @Override
    public void render(float delta) {
        // Clean before display something new
        Gdx.gl.glClearColor(19f / 255f, 111f / 255f, 99f / 255f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        stage.act(delta);

        System.out.println("Screen size : " + Gdx.graphics.getWidth() + "x" + Gdx.graphics.getHeight());
        System.out.println("Background : " + background.getWidth() + "x" + background.getHeight());

        // Begin
        game.batch.setProjectionMatrix(stage.getCamera().combined);
        game.batch.begin();

        float screenW = Gdx.graphics.getWidth();
        float screenH = Gdx.graphics.getHeight();

        System.out.println(screenW);
        System.out.println(screenH);

        game.batch.draw(background, 0, 0, screenW, screenH);

        // Blink effect
        float blink = (float) Math.abs(Math.sin(System.currentTimeMillis() * 0.002));

        // Start Game
        String pressEnter = "Appuie sur [ENTRÉE] pour jouer";
        layout.setText(font, pressEnter);
        float enterX = (Gdx.graphics.getWidth() - layout.width) / 2f;
        float enterY = (Gdx.graphics.getHeight()) / 2.7f;
        font.setColor(22f / 255f, 219f / 255f, 101f / 255f, 1f);
        font.draw(game.batch, layout, enterX, enterY);

        //Draw Character
        float xPers = (float) Gdx.graphics.getWidth() /2 - 75;

        game.batch.draw(sheet, xPers, enterY + 100);

        //Stats joueurs
        String statPlayer = "Statistiques du personnage : ";
        layout.setText(font, statPlayer);
        font.setColor(190f / 255f, 89f / 255f, 30f / 255f, 1f);
        float staty = enterY + 200;
        float statx = xPers - 170;
        font.draw(game.batch, layout, statx, staty);

        //life
        String lifePlayer = "Life : " + player.getHealth();
        layout.setText(font,lifePlayer);
        font.setColor(190f / 255f, 89f / 255f, 30f / 255f, 1f);
        font.draw(game.batch, layout, statx, staty - 30);

        //Speed
        String speedPlayer = "Speed : " + player.getSpeed();
        layout.setText(font, speedPlayer);
        font.setColor(190f / 255f, 89f / 255f, 30f / 255f, 1f);
        font.draw(game.batch, layout, statx, staty - 60);

        //Description
        String description = "";
        String difficult = "";
        if (player instanceof Samourai){
            description = "Personnage corps à corps";
            difficult = "Difficult : ***";
        } else if (player instanceof Soldier) {
            description = "Personnage distance";
            difficult = "Difficult : *";
        } else if (player instanceof Joueur1) {
            description = "Personnage distance";
            difficult = "Difficult : **";
        }

        layout.setText(font, description);
        font.setColor(190f / 255f, 89f / 255f, 30f / 255f, 1f);
        font.draw(game.batch, layout, statx, staty - 90);

        layout.setText(font, difficult);
        font.setColor(190f / 255f, 89f / 255f, 30f / 255f, 1f);
        font.draw(game.batch, layout, statx, staty - 120);

        // Quit Game
        font.setColor(22f / 255f, 219f / 255f, 101f / 255f, blink);

        game.batch.end();

        bouton.setPosition(xPers + 150 , enterY + 70);

        stage.draw();

        // Keyboard controls
        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
            game.setScreen(new PlayScreen(game, player, "maps/map_japon.tmx"));
            if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
                System.out.println("Fermeture du jeu.");
                Gdx.app.exit();
            }
        }
    }
    @Override public void show() {}
    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    @Override
    public void dispose() {
        background.dispose();
        font.dispose();
        music.stop();
        music.dispose();
    }

    public void selectCharacter(int character){

        switch (character){
            case 0 :
                sheet = samourai;
                player = new Samourai();
                break;
            case 1 :
                sheet = gangster;
                player = new Joueur1();
                break;
            case 2 :
                sheet = soldier;
                player = new Soldier();
                break;
        }
    }

    public Player getPLayer(){
        return player;
    }
}


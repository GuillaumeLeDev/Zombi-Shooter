package com.mygdx.zombieshooter.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.mygdx.zombieshooter.Main;

public class MainMenuScreen implements Screen {
    private final Main game;
    private SpriteBatch batch;
    private Texture background;
    private BitmapFont font;
    private final GlyphLayout layout;
    private final Music music;

    public MainMenuScreen(Main game) {
        this.game = game;
        this.batch = new SpriteBatch();
        this.background = new Texture("menu_bg.jpg");
        this.font = new BitmapFont();
        this.layout = new GlyphLayout();

        // Musique
        music = Gdx.audio.newMusic(Gdx.files.internal("menu_music.mp3"));
        music.setLooping(true);
        music.setVolume(0.4f);
        music.play();
    }

    @Override
    public void show() {}

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(19, 111, 99, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        batch.begin();

        float imgX = (Gdx.graphics.getWidth() - background.getWidth()) / 2f;
        float imgY = (Gdx.graphics.getHeight() - background.getHeight()) / 2f;
        batch.draw(background, imgX, imgY);

        // Clignotement du texte
        float alpha = (float)Math.abs(Math.sin(System.currentTimeMillis() * 0.002));
        font.setColor(1, 1, 0, alpha);

        // Press a key to start game
        String pressEnter = "Appuie sur [ENTRÉE] pour jouer";
        layout.setText(font, pressEnter);
        float textX = (Gdx.graphics.getWidth() - layout.width) / 2f;
        float textY = (Gdx.graphics.getHeight() / 2f) - 100;

        font.setColor(1, 1, 0, 1);
        font.draw(batch, layout, textX, textY);

        // Press echap to exit
        String pressEchap = "Appuie sur [ECHAP] pour fermer";
        layout.setText(font, pressEchap);
        float quitX = (Gdx.graphics.getWidth() - layout.width) / 1.5f;
        float quitY = textY - 40;

        font.draw(batch, layout, quitX, quitY);

        batch.end();

        // GESTION DES TOUCHES
        // Start game on [enter]
        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
            background = new Texture("MyMap.png");
            // Placeholder, plus tard, on instancies un objet Game
        }

        // Close menu on [echap]
        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
            game.setScreen(new LevelScreen(game)); // Passer à l'écran du niveau
            dispose(); // Libérer les ressources du menu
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
        batch.dispose();
        background.dispose();
        font.dispose();
    }
}

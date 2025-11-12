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
    private final SpriteBatch batch;
    private final Texture background;
    private final BitmapFont font;
    private final GlyphLayout layout;

    public MainMenuScreen(Main game) {
        this.game = game;
        this.batch = new SpriteBatch();
        this.background = new Texture("menu_bg.jpg");
        this.font = new BitmapFont();
        this.layout = new GlyphLayout();

        // Musique
        Music music = Gdx.audio.newMusic(Gdx.files.internal("menu_music.mp3"));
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

        float alpha = (float)Math.abs(Math.sin(System.currentTimeMillis() * 0.002));

        // Start game
        String pressEnter = "Appuie sur [ENTRÉE] pour jouer";
        layout.setText(font, pressEnter);
        float enterX = (Gdx.graphics.getWidth()) / 2f - 120;
        float enterY = (Gdx.graphics.getHeight()) / 2f;
        font.setColor(22, 219, 101, alpha);
        font.draw(batch, layout, enterX, enterY);

        // Quit game
        String pressEchap = "Appuie sur [ECHAP] pour fermer";
        font.setColor(22, 219, 101, alpha);
        layout.setText(font, pressEchap);
        float quitX = (Gdx.graphics.getWidth()) / 2f - 120;
        float quitY = enterY - 40;
        font.draw(batch, layout, quitX, quitY);

        batch.end();

<<<<<<< HEAD
        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
            game.setScreen(new PlayScreen(game));
=======
        // Start game on [ENTER]
        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
            game.setScreen(new LevelScreen(game));
>>>>>>> develop
            dispose();
        }

        // Close menu on [ECHAP]
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            System.out.println("Fermeture du jeu.");
            Gdx.app.exit();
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

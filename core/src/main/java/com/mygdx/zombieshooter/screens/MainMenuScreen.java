package com.mygdx.zombieshooter.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.mygdx.zombieshooter.GameMain;

public class MainMenuScreen implements Screen {
    private final GameMain game;
    private SpriteBatch batch;
    private Texture background;
    private BitmapFont font;
    GlyphLayout layout = new GlyphLayout();

    public MainMenuScreen(GameMain gameMain) {
        this.game = gameMain;
    }

    @Override
    public void show() {
        batch = new SpriteBatch();
        background = new Texture("home_menu.jpg");
        font = new BitmapFont();
        font.setColor(Color.RED);
        font.getData().setScale(1f); // Upscale text
        layout = new GlyphLayout();
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(19, 111, 99, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        int screenWidth = Gdx.graphics.getWidth();
        int screenHeight = Gdx.graphics.getHeight();

        // Title
        String title = "Zombie Shooter";
        layout.setText(font, title);
        float titleX = (screenWidth - layout.width) / 2;
        float titleY = (screenHeight + layout.height) / 2 + 50;

        // Press a key to start game
        String pressEnter = "Appuie sur [ENTRÉE] pour jouer";
        layout.setText(font, pressEnter);
        float pressX = (screenWidth - layout.width) / 2;
        float pressY = (screenHeight + layout.height) / 2 - 50;

        // Press echap to exit
        String pressEchap = "Appuie sur [ECHAP] pour fermer";
        layout.setText(font, pressEchap);
        float echapX = (screenWidth - layout.width) / 2;
        float echapY = (screenHeight + layout.height) / 2 - 100;

        batch.begin();
        batch.draw(background, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        font.draw(batch, title, titleX, titleY);
        font.draw(batch, pressEnter, pressX, pressY);
        font.draw(batch, pressEchap, echapX, echapY);
        batch.end();

        // GESTION DES TOUCHES
        // Lancer le jeu sur "Enter"
        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
            background = new Texture("placeholder.jpg");
            // Placeholder, plus tard, on instancies un objet Game
        }

        // Fermer le jeu sur echap
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            System.out.println("Fermeture du jeu.");
            Gdx.app.exit(); // Exit application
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

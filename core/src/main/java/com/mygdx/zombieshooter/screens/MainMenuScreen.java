package com.mygdx.zombieshooter.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.mygdx.zombieshooter.Main;

public class MainMenuScreen implements Screen {
    private final Main game;
    private final Texture background;
    private final BitmapFont font;
    private final GlyphLayout layout;
    private final Music music;

    public MainMenuScreen(Main game) {
        this.game = game;
        this.background = new Texture("images/background.png");
        this.font = new BitmapFont();
        this.layout = new GlyphLayout();

        this.music = Gdx.audio.newMusic(Gdx.files.internal("sound/menu_music.mp3"));
        music.setLooping(true);
        music.setVolume(0.4f);
        music.play();
    }

    @Override
    public void render(float delta) {
        // Clean before display something new
        Gdx.gl.glClearColor(0f/ 255f, 0f / 255f, 0f / 255f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        // Begin
        game.batch.begin();
        float imgX = (Gdx.graphics.getWidth() - background.getWidth()) / 2f;
        float imgY = (Gdx.graphics.getHeight() - background.getHeight()) / 2f;
        game.batch.draw(background, imgX, imgY);

        // Blink effect
        float blink = (float) Math.abs(Math.sin(System.currentTimeMillis() * 0.002));

        // Start Game
        String pressEnter = "Appuie sur [ENTRÉE] pour jouer";
        layout.setText(font, pressEnter);
        float enterX = (Gdx.graphics.getWidth() - layout.width) / 2f;
        float enterY = (Gdx.graphics.getHeight()) / 2f;
        font.setColor(221f / 255f, 64f / 255f, 58f / 255f, 1f);
        font.draw(game.batch, layout, enterX, enterY);

        // Quit Game
        String pressEchap = "Appuie sur [ÉCHAP] pour fermer";
        layout.setText(font, pressEchap);
        float quitX = (Gdx.graphics.getWidth() - layout.width) / 2f;
        float quitY = enterY - 180;
        font.setColor(22f / 255f, 219f / 255f, 101f / 255f, blink);
        font.draw(game.batch, layout, quitX, quitY);

        game.batch.end();

        // Keyboard controls
            if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
                game.setScreen(new PlayScreen(game, "maps/map_with_collision.tmx"));
            if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
                System.out.println("Fermeture du jeu.");
                Gdx.app.exit();
            }
        }
    }
    @Override public void show() {}
    @Override public void resize(int width, int height) {}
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
}

package com.mygdx.zombieshooter.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class TransitionManager {
    private final Texture image;
    private final BitmapFont font;
    private Texture blackPixel;
    private final OrthographicCamera camera;

    private float alpha = 0f;
    private boolean active = false;
    private boolean fadeOut = false;
    private String message = "";
    private Runnable onTransition;

    public TransitionManager(String imagePath) {
        image = new Texture(Gdx.files.internal(imagePath));
        font = new BitmapFont();
        font.getData().setScale(2f);

        camera = new OrthographicCamera();
    }

    public void startTransition(String msg, Runnable callback) {
        this.message = msg;
        this.onTransition = callback;

        alpha = 0f;
        fadeOut = false;
        active = true;
    }

    public void update(float delta) {
        if (!active) return;

        if (!fadeOut) {
            alpha += delta * 1.5f;
            if (alpha >= 1f) {
                alpha = 1f;
                fadeOut = true;

                if (onTransition != null) onTransition.run();
            }
        } else {
            alpha -= delta * 1.2f;
            if (alpha <= 0f) {
                alpha = 0f;
                active = false;
            }
        }
    }

    public void render(SpriteBatch batch) {
        if (!active) return;

        float w = Gdx.graphics.getWidth();
        float h = Gdx.graphics.getHeight();

        camera.setToOrtho(false, w, h);
        camera.update();
        batch.setProjectionMatrix(camera.combined);

        batch.begin();

        batch.setColor(1, 1, 1, alpha);

        batch.draw(image, 0, 0, w, h);

        GlyphLayout layout = new GlyphLayout(font, message);
        float textX = (w - layout.width) / 2f;
        float textY = h / 2f;

        font.setColor(1, 1, 1, alpha);
        font.draw(batch, layout, textX, textY);

        batch.setColor(1, 1, 1, 1);
        batch.end();
    }

    public void dispose() {
        image.dispose();
        font.dispose();
    }
}

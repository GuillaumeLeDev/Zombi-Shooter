package com.mygdx.zombieshooter.ui;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.gdx.graphics.Color;

public class HUD {

    private final Stage stage;
    private final Viewport viewport;

    private final Label scoreLabel;
    private final Label healthLabel;
    private final Label titleLabel;

    public HUD(SpriteBatch batch) {
        viewport = new FitViewport(800, 480, new OrthographicCamera());
        stage = new Stage(viewport, batch);

        BitmapFont font = new BitmapFont();
        titleLabel = new Label("Zombie Shooter", new Label.LabelStyle(font, Color.RED));
        scoreLabel = new Label("Score: 0", new Label.LabelStyle(font, Color.WHITE));
        healthLabel = new Label("Vie: 100", new Label.LabelStyle(font, Color.BLUE));

        Table table = new Table();
        table.top();
        table.setFillParent(true);

        table.add(titleLabel).expandX().padTop(10);
        table.row();

        Table infoRow = new Table();
        infoRow.left();
        infoRow.add(scoreLabel).padLeft(10);
        infoRow.add(healthLabel).expandX().right().padRight(10);
        table.add(infoRow).expandX().padTop(10);

        stage.addActor(table);
    }

    public void render() {
        stage.draw();
    }

    public void dispose() {
        stage.dispose();
    }

    public Stage getStage() {
        return stage;
    }
}

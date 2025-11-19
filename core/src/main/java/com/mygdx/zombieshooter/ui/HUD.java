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
    private final Label titleLabel;
    private final Label scoreLabel;
    private final Label healthLabel;
    //private final Label timerLabel;
    private float addTime = 0f;
    private int minutes;

    public HUD(SpriteBatch batch) {
        Viewport viewport = new FitViewport(800, 480, new OrthographicCamera());
        stage = new Stage(viewport, batch);

        BitmapFont font = new BitmapFont();

        titleLabel  = new Label("Zombie Shooter", new Label.LabelStyle(font, Color.RED));
        scoreLabel  = new Label("Score: 0",        new Label.LabelStyle(font, Color.WHITE));
        healthLabel = new Label("Vie: ",        new Label.LabelStyle(font, Color.BLUE));
        //timerLabel = new Label("Temps: 00:00", new Label.LabelStyle(font, Color.YELLOW));

        Table table = new Table();
        table.top();
        table.setFillParent(true);

        table.add(titleLabel).expandX().padTop(10);
        table.row();

        Table infoRow = new Table();
        infoRow.left();
        infoRow.add(scoreLabel).padLeft(10);
        infoRow.add(healthLabel).expandX().right().padRight(10);
        //infoRow.add(timerLabel).colspan(2).padTop(5);
        table.add(infoRow).expandX().padTop(10);

        stage.addActor(table);
    }

    public void setScore(int score) {
        scoreLabel.setText("Score: " + score);
    }

    public void setHealth(int health) {
        healthLabel.setText("Vie: " + health);
    }

    public void render(float delta) {

       /* addTime += delta;

        int totalSeconds = (int) addTime;
        minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;

        timerLabel.setText(String.format("Temps: %02d:%02d", minutes, seconds));*/
        stage.act(delta);
        stage.draw();
        //System.out.println(minutes);
    }

    public void dispose() {
        stage.dispose();
    }

    public Stage getStage() {
        return stage;
    }

    /*public float getTime(){
        return minutes;
    }*/
}


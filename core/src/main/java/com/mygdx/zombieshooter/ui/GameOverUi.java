package com.mygdx.zombieshooter.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

public class GameOverUi {
    private final Stage GameOverStage;
    private final BitmapFont font;

    public interface GameOverListener {

        void onQuitClicked();
    }

    public GameOverUi(GameOverListener listener) {

        GameOverStage = new Stage(new ScreenViewport());
        font = new BitmapFont();

        TextButton.TextButtonStyle style = new TextButton.TextButtonStyle();

        //Style Button
        style.font = font;
        style.fontColor = Color.WHITE;
        style.downFontColor = Color.GRAY;
        style.overFontColor = Color.LIGHT_GRAY;

        Table table = new Table();
        table.setFillParent(true);

        TextButton quitBtn = new TextButton("QUIT", style);
        quitBtn.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                listener.onQuitClicked();
            }
        });

        table.row();
        table.add(quitBtn).width(200).height(50).pad(10);
        GameOverStage.addActor(table);
    }

    public Stage getStage() {
        return GameOverStage;
    }

    public void dispose() {
        GameOverStage.dispose();
        font.dispose();
    }
}

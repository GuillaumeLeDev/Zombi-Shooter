package com.mygdx.zombieshooter.logic;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

public class PauseMenuUi {

    private final Stage pauseStage;
    private final PauseMenuListener listener;

    public interface PauseMenuListener {
        void onResumeClicked();
        void onQuitClicked();
    }

    public PauseMenuUi(PauseMenuListener listener) {
        this.listener = listener;

        pauseStage = new Stage(new ScreenViewport());
        final BitmapFont font = new BitmapFont();

        TextButton.TextButtonStyle style = new TextButton.TextButtonStyle();

        //Style Button

        style.font = font;
        style.fontColor = Color.WHITE;
        style.downFontColor = Color.GRAY;
        style.overFontColor = Color.LIGHT_GRAY;


        Table table = new Table();
        table.setFillParent(true);

        TextButton resumeBtn = new TextButton("RESUME", style);
        TextButton quitBtn = new TextButton("QUIT", style);

        resumeBtn.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                listener.onResumeClicked();
            }
        });

        quitBtn.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                listener.onQuitClicked();
            }
        });

        table.add(resumeBtn).width(200).height(50).pad(10);
        table.row();
        table.add(quitBtn).width(200).height(50).pad(10);
        pauseStage.addActor(table);
    }

    public Stage getStage() {
        return pauseStage;
    }

    public void dispose() {
        pauseStage.dispose();
    }
}

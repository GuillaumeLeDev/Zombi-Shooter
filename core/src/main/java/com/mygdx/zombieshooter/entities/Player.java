package com.mygdx.zombieshooter.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import java.util.Arrays;

public class Player {
    private float x, y, speed;
    private String direction;
    private float stateTime;
    private Texture sheet;
    private Animation<TextureRegion> walkDown, walkLeft, walkRight, walkUp;
    private TextureRegion currentFrame;

    //Manage life
    private int health = 100;
    private boolean alive = true;

    public Player(float startX, float startY) {
        this.x = startX;
        this.y = startY;
        this.speed = 100f;
        this.direction = "down";

        sheet = new Texture("player_walk.png");
        TextureRegion[][] tmp = TextureRegion.split(sheet, 128, 128);
        TextureRegion[] frames = tmp[0];

        // Player walk
        walkDown = new Animation<>(0.1f, Arrays.copyOfRange(frames, 0, 4));
        walkUp = new Animation<>(0.1f, Arrays.copyOfRange(frames, 0, 4));
        walkRight = new Animation<>(0.1f, Arrays.copyOfRange(frames, 0, 4));

        TextureRegion[] leftFrames = new TextureRegion[4];
        for (int i = 0; i < 4; i++) {
            leftFrames[i] = new TextureRegion(frames[i]);
            leftFrames[i].flip(true, false);
        }
        walkLeft = new Animation<>(0.1f, leftFrames);

        walkDown.setPlayMode(Animation.PlayMode.LOOP);
        walkLeft.setPlayMode(Animation.PlayMode.LOOP);
        walkRight.setPlayMode(Animation.PlayMode.LOOP);
        walkUp.setPlayMode(Animation.PlayMode.LOOP);

        stateTime = 0f;
        currentFrame = walkDown.getKeyFrame(0);
    }

    public void update(float delta) {
        if (!alive) return;

        stateTime += delta;
        boolean moving = false;

        if (Gdx.input.isKeyPressed(Input.Keys.LEFT))  { x -= speed * delta; direction = "left";  moving = true; }
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) { x += speed * delta; direction = "right"; moving = true; }
        if (Gdx.input.isKeyPressed(Input.Keys.UP))    { y += speed * delta; direction = "up";    moving = true; }
        if (Gdx.input.isKeyPressed(Input.Keys.DOWN))  { y -= speed * delta; direction = "down";  moving = true; }

        if (moving) {
            switch (direction) {
                case "up":    currentFrame = walkUp.getKeyFrame(stateTime, true); break;
                case "left":  currentFrame = walkLeft.getKeyFrame(stateTime, true); break;
                case "right": currentFrame = walkRight.getKeyFrame(stateTime, true); break;
                default:      currentFrame = walkDown.getKeyFrame(stateTime, true); break;
            }
        } else {
            switch (direction) {
                case "up":    currentFrame = walkUp.getKeyFrames()[0]; break;
                case "left":  currentFrame = walkLeft.getKeyFrames()[0]; break;
                case "right": currentFrame = walkRight.getKeyFrames()[0]; break;
                default:      currentFrame = walkDown.getKeyFrames()[0]; break;
            }
        }
    }

    public void render(SpriteBatch batch) {
        if (alive) {
            batch.draw(currentFrame, x, y, 48, 48);
        }
    }

    public void takeDamage(int amount) {
        health -= amount;
        if (health <= 0) {
            alive = false;
        }
    }

    public float getX() { return x; }
    public float getY() { return y; }
    public int getHealth() { return health; }
    public boolean isAlive() { return alive; }
    public String getDirection() {
        return direction;
    }

    public void dispose() {
        sheet.dispose();
    }
}

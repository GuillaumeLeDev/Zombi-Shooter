package com.mygdx.zombieshooter.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.mygdx.zombieshooter.world.GameMap;

import java.util.Arrays;

public class Player {
    private float x, y;
    private final float speed;
    private String direction;
    private float stateTime;
    private final Texture sprite;
    private final Animation<TextureRegion> walkDown, walkLeft, walkRight, walkUp;
    private TextureRegion currentFrame;

    private int health = 100;
    private boolean isAlive = true;

    // Create hitbox for player
    private static final float SPRITE_W = 48f, SPRITE_H = 48f;
    private static final float HIT_W = 26f, HIT_H = 30f;
    private static final float HIT_OFF_X = (SPRITE_W - HIT_W) / 2f;
    private static final float HIT_OFF_Y = 0f;

    public Player(float startX, float startY) {
        this.x = startX;
        this.y = startY;
        this.speed = 100f;
        this.direction = "down";

        // Split sprites images for animation
        sprite = new Texture("player_walk.png");
        TextureRegion[][] tmp = TextureRegion.split(sprite, 128, 128);
        TextureRegion[] frames = tmp[0];

        // Enumerate on each frame to create animation
        TextureRegion[] leftFrames = new TextureRegion[4];
        for (int i = 0; i < 4; i++) {
            leftFrames[i] = new TextureRegion(frames[i]);
            leftFrames[i].flip(true, false);
        }

        // Player walk
        walkDown = new Animation<>(0.1f, Arrays.copyOfRange(frames, 0, 4));
        walkUp = new Animation<>(0.1f, Arrays.copyOfRange(frames, 0, 4));
        walkRight = new Animation<>(0.1f, Arrays.copyOfRange(frames, 0, 4));
        walkLeft = new Animation<>(0.1f, leftFrames);

        walkDown.setPlayMode(Animation.PlayMode.LOOP);
        walkLeft.setPlayMode(Animation.PlayMode.LOOP);
        walkRight.setPlayMode(Animation.PlayMode.LOOP);
        walkUp.setPlayMode(Animation.PlayMode.LOOP);

        stateTime = 0f;
        currentFrame = walkDown.getKeyFrame(0);
    }

    public Rectangle getBounds() {
        return new Rectangle(x + HIT_OFF_X, y + HIT_OFF_Y, HIT_W, HIT_H);
    }

    public void update(float delta, GameMap map) {
        if (!isAlive) return;

        stateTime += delta;

        float dx = 0, dy = 0;
        boolean moving = false;

        if (Gdx.input.isKeyPressed(Input.Keys.LEFT))  { dx -= speed * delta; direction = "left";  moving = true; }
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) { dx += speed * delta; direction = "right"; moving = true; }
        if (Gdx.input.isKeyPressed(Input.Keys.UP))    { dy += speed * delta; direction = "up";    moving = true; }
        if (Gdx.input.isKeyPressed(Input.Keys.DOWN))  { dy -= speed * delta; direction = "down";  moving = true; }

        // Correct direction
        Rectangle hitbox = getBounds();
        map.moveWithCollisions(hitbox, dx, dy);

        // New position after collision
        this.x = hitbox.x - HIT_OFF_X;
        this.y = hitbox.y - HIT_OFF_Y;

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
        if (isAlive) {
            batch.draw(currentFrame, x, y, 48, 48);
        }
    }

    public void takeDamage(int amount) {
        health -= amount;
        if (health <= 0) {
            isAlive = false;
        }
    }

    public float getX() { return x; }
    public float getY() { return y; }
    public int getHealth() { return health; }
    public boolean isAlive() { return isAlive; }
    public String getDirection() {
        return direction;
    }

    public void dispose() {
        sprite.dispose();
    }
}

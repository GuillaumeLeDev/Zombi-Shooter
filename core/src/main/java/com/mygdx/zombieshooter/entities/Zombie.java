package com.mygdx.zombieshooter.entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

import java.util.Arrays;

public class Zombie {
    private float x, y;
    private float speed = 40f;
    private int health = 100;
    private Texture sheet;
    private Animation<TextureRegion> walkDown, walkLeft, walkRight, walkUp;
    private TextureRegion currentFrame;
    private String direction = "down";
    private float stateTime = 0f;
    private boolean active = true;



    // Attaque
    private float attackCooldown = 1f;
    private float attackTimer = 0f;

    public Zombie(float x, float y) {
        this.x = x;
        this.y = y;

        sheet = new Texture("zombie_walk.png");
        TextureRegion[][] tmp = TextureRegion.split(sheet, 128, 128);
        TextureRegion[] frames = tmp[0];

        // Animate enemy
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

        currentFrame = walkDown.getKeyFrame(0);
    }

    public void update(float delta, float playerX, float playerY) {
        if (!active) return;

        stateTime += delta;
        attackTimer += delta;

        // Follow player
        float dx = playerX - x;
        float dy = playerY - y;
        float dist = (float) Math.sqrt(dx * dx + dy * dy);

        if (dist > 1f) {
            x += (dx / dist) * speed * delta;
            y += (dy / dist) * speed * delta;

            // Determine main direction
            if (Math.abs(dx) > Math.abs(dy)) {
                direction = (dx > 0) ? "right" : "left";
            } else {
                direction = (dy > 0) ? "up" : "down";
            }
        }

        // Choose frame depends on direction
        switch (direction) {
            case "up":    currentFrame = walkUp.getKeyFrame(stateTime, true); break;
            case "left":  currentFrame = walkLeft.getKeyFrame(stateTime, true); break;
            case "right": currentFrame = walkRight.getKeyFrame(stateTime, true); break;
            default:      currentFrame = walkDown.getKeyFrame(stateTime, true); break;
        }
    }

    public void render(SpriteBatch batch) {
        if (active)
            batch.draw(currentFrame, x, y, 48, 48);
    }

    // Receive damage
    public void takeDamage(int amount) {
        health -= amount;
        if (health <= 0) {
            active = false;
        }
    }

    // Manage cool down
    public boolean canAttack() {
        return attackTimer >= attackCooldown;
    }

    public void resetAttack() {
        attackTimer = 0f;
    }

    public boolean isActive() { return active; }
    public float getX() { return x; }
    public float getY() { return y; }

    public void dispose() {
        sheet.dispose();
    }

    public TextureRegion getCurrentFrame() {
        return currentFrame;
    }

    public void update(float delta) {

    }


}

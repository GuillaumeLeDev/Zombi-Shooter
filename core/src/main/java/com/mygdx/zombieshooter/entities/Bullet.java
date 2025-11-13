package com.mygdx.zombieshooter.entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;

public class Bullet {
    private float x, y;
    private float speed = 300f;
    private int damage;
    private String path;

    private float vx, vy;
    private boolean active = true;
    private final Texture texture;
    private float bulletDistance, range;

    public Bullet(float startX, float startY, float cibleX, float cibleY, int damage, float speed, String path, float range) {
        this.x = startX;
        this.y = startY;
        this.damage = damage;
        this.speed = speed;
        this.path = path;
        this.range = range;

        float dx = cibleX - startX;
        float dy = cibleY - startY;
        float distance = (float) Math.sqrt(dx * dx + dy * dy);

        if ( distance != 0){
            vx = dx / distance;
            vy = dy / distance;
        } else {
            vx = 0;
            vy = 0;
        }

        this.texture = new Texture(this.path);
    }

    public void update(float delta) {

        x += vx * speed * delta;
        y += vy * speed * delta;

        bulletDistance += speed*delta;
        if (bulletDistance >= range){
            active = false;
        }

    }

    public void render(SpriteBatch batch) {
        batch.draw(texture, x, y, 4, 4);
    }

    public boolean isActive() {
        return active;
    }

    public void dispose() {
        texture.dispose();
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, 8, 8);
    }

    public float getX() { return x; }
    public float getY() { return y; }
    public void setActive(boolean value) { this.active = value; }

    public int getDamage(){
        return this.damage;
    }
}

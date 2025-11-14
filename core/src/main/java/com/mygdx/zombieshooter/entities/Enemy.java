package com.mygdx.zombieshooter.entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.mygdx.zombieshooter.entities.enums.State;

import java.util.Arrays;

public class Enemy implements Character{
    protected float x, y;
    float speed = 40f;
    private int health = 100;
    private Texture sheet;
    private Animation<TextureRegion> walkDown, walkLeft, walkRight, walkUp;
    private TextureRegion currentFrame;
    protected String direction = "right";
    private float stateTime = 0f;
    private boolean alive = true;
    private String path;
    private int nbSprite;
    private int damage;
    private int hitBox;
    private int score;
    private State state = State.IDLE;
    private boolean move = false;
    private boolean onAttack = false;
    private float attackCooldown = 1f;
    private float attackTimer = 0f;

    public Enemy(float x, float y, String path, int health, float speed, float attackCooldown, int nbSprite, int damage, int hitBox, int score) {
        this.x = x;
        this.y = y;
        this.health = health;
        this.speed = speed;
        this.attackCooldown = attackCooldown;
        this.nbSprite = nbSprite;
        this.path = path;
        this.damage = damage;
        this.hitBox = hitBox;
        this.score = score;

        loadSheet(path, nbSprite);
    }

    public void update(float delta, float playerX, float playerY) {
        if (!alive) return;

        stateTime += delta;
        attackTimer += delta;

        float attackRange = 30f;

        // Déplacement
        float dx  = playerX - getX();
        float dy  = playerY -  getY();
        float dist = (float) Math.sqrt(dx*dx + dy*dy);

        if (dist > 1){
            x += (dx / dist) * speed * delta;
            y += (dy / dist) * speed * delta;

            if (Math.abs(dx) > Math.abs(dy)) {
                direction = (dx > 0) ? "right" : "left";}
        }
        if (dist > 1f) {
            setState(com.mygdx.zombieshooter.entities.enums.State.RUN);
        } else {
            setState(com.mygdx.zombieshooter.entities.enums.State.IDLE);
        }




    }

    public void render(SpriteBatch batch) {
        if (alive)
            batch.draw(currentFrame, x, y, 48, 48);
    }

    public void takeDamage(int amount) {
        this.health -= amount;
        if (this.health <= 0) {
            alive = false;
        }
    }

    public boolean canAttack() {
        return attackTimer >= this.attackCooldown;
    }

    public void resetAttack() {
        attackTimer = 0f;
    }

    public boolean isAlive() { return alive; }

    public float getX() { return x; }
    public float getY() { return y; }

    public void dispose() {
        sheet.dispose();
    }

    @Override
    public void loadSheet(String path, int nbSprite) {

        if (sheet != null) sheet.dispose();

        sheet = new Texture(path);

        TextureRegion[][] tmp = TextureRegion.split(sheet, 128, 128);
        TextureRegion[] frames = tmp[0];

        walkRight = new Animation<>(0.1f, Arrays.copyOfRange(frames, 0, nbSprite));

        TextureRegion[] leftFrames = new TextureRegion[nbSprite];
        for (int i = 0; i < nbSprite; i++) {
            leftFrames[i] = new TextureRegion(frames[i]);
            leftFrames[i].flip(true, false);
        }
        walkLeft = new Animation<>(0.1f, leftFrames);

        walkLeft.setPlayMode(Animation.PlayMode.LOOP);
        walkRight.setPlayMode(Animation.PlayMode.LOOP);

        stateTime = 0f;
        currentFrame = walkRight.getKeyFrame(0);
    }

    @Override
    public boolean onMove() {
        return move;
    }

    @Override
    public boolean isAttack() {
        return onAttack;
    }

    public int getDamage(){
        return damage;
    }

    @Override
    public int getHealth() {
        return health;
    }

    public int getHitBox(){
        return hitBox;
    }

    public int getScore(){
        return score;
    }
    //Temporaire sera géré dans zombie plus tard
    public void setState(State majState){
        this.state = majState;
        switch (majState) {
            case IDLE:    loadSheet("Homeless_1/Idle_2.png", 11); move = false; break;
            case RUN:    loadSheet("Homeless_1/Walk.png",8); move = true; break;
            case MELEE:  loadSheet("Homeless_1/Attack_1.png",5); move = true; break;
            case DEAD:    loadSheet("Homeless_1/Dead.png",4); move = true; break;
            case HURT: loadSheet("Homeless_1/Hurt.png",3);move = true;
        }
    }

    public State getState(){
        return state;
    }

}

package com.mygdx.zombieshooter.entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.mygdx.zombieshooter.entities.enums.State;
import com.mygdx.zombieshooter.entities.interfaces.Character;
import com.badlogic.gdx.math.Rectangle;
import com.mygdx.zombieshooter.world.GameMap;

import java.util.Arrays;

public abstract class Enemy implements Character {
    private float x, y;
    private float speed = 40f;
    private int health = 100;
    private Texture sheet;

    protected Animation<TextureRegion> walkLeft, walkRight;
    protected TextureRegion currentFrame;
    private String direction = "right";
    private float stateTime = 0f;

    private boolean alive = true;
    private String path;
    private int nbSprite;

    private int damage;
    private int score;

    protected State state = State.IDLE;
    private boolean move = false;
    private boolean enemyHurt= false;

    private boolean onAttack = false;
    private float attackCooldown = 1f;
    private float attackTimer = 0f;
    private int range;
    private int tildWith;
    private int tildHeight;

    public Enemy(float x, float y, String path, int nbSprite, int health, float speed, float attackCooldown, int damage, int score, int range, int tildWith, int tildHeight) {
        this.x = x;
        this.y = y;
        this.health = health;
        this.speed = speed;
        this.attackCooldown = attackCooldown;
        this.nbSprite = nbSprite;
        this.path = path;
        this.damage = damage;
        this.score = score;
        this.range = range;
        this.tildWith = tildWith;
        this.tildHeight = tildHeight;


        loadSheet(path, nbSprite);
    }

    public void update(float delta, float playerX, float playerY, GameMap map) {
        if (!alive) return;

        stateTime += delta;

        if(this.isAlive()) {

            attackTimer += delta;
            move = false;
            onAttack = false;
            enemyHurt = false;

            // Déplacement
            float dx = playerX - getX();
            float dy = playerY - getY();
            float dist = (float) Math.sqrt(dx * dx + dy * dy);

            if (dist > range) {
                x += (dx / dist) * speed * delta;
                y += (dy / dist) * speed * delta;
                move = true;

                if (Math.abs(dx) > Math.abs(dy)) {
                    direction = (dx > 0) ? "right" : "left";
                }
            } else {
                onAttack = true;
            }

            State newState;
            if (enemyHurt) {
                newState = State.HURT;
            } else if (onAttack) {
                newState = State.MELEE;
            } else if (move) {
                newState = State.RUN;
            } else {
                newState = State.IDLE;
            }

            if (newState != state) {
                setState(newState);
            }

            boolean left;

            if (direction == "left") {
                left = true;
            } else {
                left = false;
            }

            if (state == State.MELEE) {
                if (left) {
                    currentFrame = walkLeft.getKeyFrame(stateTime, false);
                } else {
                    currentFrame = walkRight.getKeyFrame(stateTime, false);
                }
            } else if (state == State.RUN) {
                if (left) {
                    currentFrame = walkLeft.getKeyFrame(stateTime, true);
                } else {
                    currentFrame = walkRight.getKeyFrame(stateTime, true);
                }
            } else {
                if (left) {
                    currentFrame = walkLeft.getKeyFrame(stateTime, true);
                } else {
                    currentFrame = walkRight.getKeyFrame(stateTime, true);
                }
            }
        } else {
            setState(State.DEAD);
            currentFrame = walkRight.getKeyFrame(stateTime, false);
        }
    }

    protected abstract void onStateChanged(State newState);

    public void render(SpriteBatch batch) {
        if (alive)
            batch.draw(currentFrame, x, y, 48, 48);
    }

    public void takeDamage(int amount) {
        this.health -= amount;
        if (this.health <= 0) {
            alive = false;
        }
        enemyHurt = true;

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

        TextureRegion[][] tmp = TextureRegion.split(sheet, tildWith, tildHeight);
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
    public final void setState(State newState) {
        if (this.state == newState) return;

        this.state = newState;
        stateTime = 0f;

        onStateChanged(newState);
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

    public int getScore(){
        return score;
    }

    public State getState(){
        return state;
    }

    public int getRange(){
        return range;
    }

    public Rectangle getHitbox() {
        return new Rectangle(x +16, y, 16, 24);
    }

    public Rectangle getAttackHitbox(){
        Rectangle body = getHitbox();

        if (direction == "right"){
            return new Rectangle(body.x + body.width, body.y, range, body.height);
        } else {
            return new Rectangle(body.x - range, body.y, range, body.height);
        }

    }


}

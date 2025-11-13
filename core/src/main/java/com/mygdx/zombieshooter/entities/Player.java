package com.mygdx.zombieshooter.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.mygdx.zombieshooter.entities.enums.State;

import java.util.Arrays;

public class Player implements Character {
    private float x, y, speed;
    private String direction;
    private float stateTime;
    private Texture sheet;
    private Animation<TextureRegion> walkLeft, walkRight;
    private TextureRegion currentFrame;
    private Weapon weapon;
    private State state = State.IDLE;
    private String path;
    private int nbSprite;
    private boolean move = false;
    private boolean onAttack = false;
    private float attackTimer = 0f;

    //Gestion de vie
    private int health = 100;
    private boolean alive = true;

    public Player(float startX, float startY, String path, int nbSprite) {
        this.x = startX;
        this.y = startY;
        this.speed = 100f;
        // A modifier pour passer sur un enum
        this.direction = "right";
        this.path = path;

        loadSheet(path, nbSprite);
    }

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    public void update(float delta, OrthographicCamera camera) {
        if (!alive) return;

        stateTime += delta;
        move = false;

        if (Gdx.input.isKeyPressed(Input.Keys.A)) {
            x -= speed * delta;
            move = true;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.D)) {
            x += speed * delta;
            move = true;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.W)) {
            y += speed * delta;
            move = true;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.S)) {
            y -= speed * delta;
            move = true;
        }

        if (onAttack) {
            attackTimer -= delta;
            if (attackTimer <= 0f) {
                onAttack = false;
            }
        }

        State stateOK;
        if (onAttack) {
            stateOK = State.MELEE;
        } else if (move) {
            stateOK = State.RUN;
        } else {
            stateOK = State.IDLE;
        }

        if (stateOK != state) {
            setState(stateOK);
        }

        updateDirection(camera);

        if (weapon != null) {
            weapon.update(delta);
        }

        boolean left;

        if(direction == "left"){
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
    }

    private void updateDirection(OrthographicCamera camera){
        Vector3 souris = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
        camera.unproject(souris);

        float X = x + 24;
        float Y = y + 21;

        float dx = souris.x - X;
        float dy = souris.y - Y;

        float angle = MathUtils.atan2(dy, dx)*MathUtils.radiansToDegrees;

        System.out.println(angle);

        //A supprimer les up et down

        if (angle >=0 && angle<=90 ){
            direction = "right";
        } else if(angle<=0 && angle >= -90) {
            direction = "right";
        } else if (angle >= 90.01 && angle <= 180 ) {
            direction = "left";
        } else {
            direction = "left";
        }

    }

    public Bullet shoot(float cibleX, float cibleY){
        if (weapon == null) return null;

        float X = x + 30;
        float Y = y +15;

        Bullet b = weapon.tryShoot(X, Y, cibleX, cibleY);

        if (b != null) {
            onAttack = true;
            attackTimer = 0.50f;
        }

        return b;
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

    @Override
    public int getDamage() {
        return weapon.getDamage();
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

    public void setState(State majState){

        if (this.state == majState) return;

        this.state = majState;

        switch (majState) {
            case IDLE:
                loadSheet("Gangsters_1/Idle_2.png", 11);
                walkLeft.setPlayMode(Animation.PlayMode.LOOP);
                walkRight.setPlayMode(Animation.PlayMode.LOOP);
                break;
            case RUN:
                loadSheet("Gangsters_1/Walk.png", 10);
                walkLeft.setPlayMode(Animation.PlayMode.LOOP);
                walkRight.setPlayMode(Animation.PlayMode.LOOP);
                break;
            case MELEE:
                loadSheet("Gangsters_1/Shot.png", 4);
                walkLeft.setPlayMode(Animation.PlayMode.NORMAL);
                walkRight.setPlayMode(Animation.PlayMode.NORMAL);
                break;
            case HURT:
                loadSheet("Gangsters_1/Hurt.png", 5);
                walkLeft.setPlayMode(Animation.PlayMode.NORMAL);
                walkRight.setPlayMode(Animation.PlayMode.NORMAL);
                break;
            case DEAD:
                loadSheet("Gangsters_1/Dead.png", 5);
                walkLeft.setPlayMode(Animation.PlayMode.NORMAL);
                walkRight.setPlayMode(Animation.PlayMode.NORMAL);
                break;
        }
    }

    public State getState(){
        return state;
    }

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

}

package com.mygdx.zombieshooter.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.mygdx.zombieshooter.entities.enums.AttackType;
import com.mygdx.zombieshooter.entities.enums.State;
import com.mygdx.zombieshooter.entities.interfaces.Attacker;
import com.mygdx.zombieshooter.entities.interfaces.Character;
import com.mygdx.zombieshooter.entities.player.Samourai;
import com.mygdx.zombieshooter.world.GameMap;

import java.util.Arrays;


public abstract class Player implements Character, Attacker {
    private float x, y, speed;
    private String direction;
    private float stateTime;
    private Texture sheet;
    protected Animation<TextureRegion> walkLeft, walkRight;
    protected TextureRegion currentFrame;
    private Weapon weapon;
    protected State state = State.IDLE;
    private String path_IDLE;
    private int nbSprite_IDLE;

    protected boolean walk = false;
    protected boolean run = false;
    protected boolean onAttack = false;
    protected boolean playerHurt = false;
    protected boolean shot = false;
    protected float attackTimer = 0f;
    protected float shotTimer = 0f;
    protected static final float shotDuration = 0.5f;

    //Gestion de vie
    private int health = 100;
    private boolean alive = true;
    private final Rectangle hitbox;
    private final float hitboxX = 16;
    private int tildWidht;
    private int tildHeight;


    protected boolean alreadyHit = false;

    public Player(float startX, float startY,String path_IDLE, int nbSprite_IDLE, int health, int speed, int tildWidht, int tildHeight) {
        this.x = startX;
        this.y = startY;
        this.direction = "right";
        this.health = health;
        this.speed = speed;
        this.path_IDLE = path_IDLE;
        this.nbSprite_IDLE = nbSprite_IDLE;
        this.tildWidht = tildWidht;
        this.tildHeight = tildHeight;

        float width = 16f;
        float height = 24f;

        hitbox = new Rectangle(x + hitboxX , y, width, height);

        loadSheet(path_IDLE, nbSprite_IDLE);
    }

    public final void setState(State StateOk) {
        if (this.state == StateOk) return;

        this.state = StateOk;
        stateTime = 0f;

        onStateChanged(StateOk);
    }

    protected abstract void onStateChanged(State StateOk);

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    public void update(float delta, OrthographicCamera camera, GameMap map) {
        // Pour gestion des collisions
        stateTime += delta;

        if(this.isAlive()) {
            walk = false;
            playerHurt = false;
            run = false;

            float dx = 0;
            float dy = 0;

            // Control
            if (Gdx.input.isKeyPressed(Input.Keys.A) && Gdx.input.isKeyPressed(Input.Keys.SHIFT_LEFT)) {
                dx -= (speed * 1.25) * delta;
                run = true;
            }

            if (Gdx.input.isKeyPressed(Input.Keys.D) && Gdx.input.isKeyPressed(Input.Keys.SHIFT_LEFT)) {
                dx += (speed * 1.25) * delta;
                run = true;
            }

            if (Gdx.input.isKeyPressed(Input.Keys.W) && Gdx.input.isKeyPressed(Input.Keys.SHIFT_LEFT)) {
                dy += (speed * 1.25) * delta;
                run = true;
            }

            if (Gdx.input.isKeyPressed(Input.Keys.S) && Gdx.input.isKeyPressed(Input.Keys.SHIFT_LEFT)) {
                dy -= (speed * 1.25) * delta;
                run = true;
            }

            if (Gdx.input.isKeyPressed(Input.Keys.A)) {
                dx -= speed * delta;
                walk = true;
            }
            if (Gdx.input.isKeyPressed(Input.Keys.D)) {
                dx += speed * delta;
                walk = true;
            }
            if (Gdx.input.isKeyPressed(Input.Keys.W)) {
                dy += speed * delta;
                walk = true;
            }
            if (Gdx.input.isKeyPressed(Input.Keys.S)) {
                dy -= speed * delta;
                walk = true;
            }

            map.moveWithCollisions(hitbox, dx, dy);
                x = hitbox.x - hitboxX;
                y = hitbox.y;

            if (onAttack) {
                attackTimer -= delta;
                if (attackTimer <= 0f) {
                    onAttack = false;
                }
            }

            if (shot) {
                shotTimer -= delta;
                if (shotTimer <= 0f) {
                    shot = false;
                }
            }

            handleAttacks(delta, camera, map);

            State stateOK;

            if (playerHurt) {
                stateOK = State.HURT;
            } else if (onAttack) {
                if (state == State.MELEE || state == State.MELEE2 || state == State.MELEE3 || state == State.PROTECT) {
                    stateOK = state;
                } else {
                    stateOK = State.MELEE;
                }
            } else if (shot) {
                stateOK = State.SHOT;
            } else if (run) {
                stateOK = State.RUN;
            } else if (walk) {
                stateOK = State.WALK;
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

            if (direction == "left") {
                currentFrame = walkLeft.getKeyFrame(stateTime, false);
            } else {
                currentFrame = walkRight.getKeyFrame(stateTime, false);
            }
        } else {
            setState(State.DEAD);
            currentFrame = walkRight.getKeyFrame(stateTime, false);
        }
    }

    protected void handleAttacks(float delta, OrthographicCamera camera, GameMap map) {

        if (Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {

            if (weapon != null && canAttack()) {
                Vector3 mouse = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
                camera.unproject(mouse);

                float originX;
                float originY;

                if (direction == "left") {
                    originX = this.getX() + 10;
                    originY = this.getY() + 15;
                } else {
                    originX = this.getX() + 20;
                    originY = this.getY() + 15;
                }

                weapon.attack(this, originX, originY, mouse.x, mouse.y, AttackType.SHOT);

                shot = true;
                shotTimer = shotDuration;
            }
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {

            if (weapon != null && canAttack()) {

                float originX = this.getX() + 24;
                float originY = this.getY() + 24;

                weapon.attack(this, originX, originY, originX, originY, AttackType.MELEE);
                onAttack = true;
                alreadyHit = false;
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

    public void render(SpriteBatch batch) {
        if (alive) {
            batch.draw(currentFrame, x, y, 48, 48);
        } else {
            batch.draw(currentFrame, x, y, 48, 48);
        }
    }

    public void takeDamage(int amount) {
        health -= amount;
        if (health <= 0) {
            alive = false;
        }
        playerHurt = true;
    }

    @Override
    public int getDamage() {
        return weapon.getMeleeDamage();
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

    public State getState(){
        return state;
    }

    public void loadSheet(String path, int nbSprite) {

        if (sheet != null) sheet.dispose();
        sheet = new Texture(path);

        TextureRegion[][] tmp = TextureRegion.split(sheet, tildWidht, tildHeight);
        TextureRegion[] frames = tmp[0];

        walkRight = new Animation<>(0.1f, Arrays.copyOfRange(frames, 0, nbSprite));

        TextureRegion[] leftFrames = new TextureRegion[nbSprite];
        for (int i = 0; i < nbSprite; i++) {
            leftFrames[i] = new TextureRegion(frames[i]);
            leftFrames[i].flip(true, false);
        }
        walkLeft = new Animation<>(0.1f, leftFrames);


        if (this.getState() != State.DEAD) {
            walkLeft.setPlayMode(Animation.PlayMode.LOOP);
            walkRight.setPlayMode(Animation.PlayMode.LOOP);
        } else {
            walkLeft.setPlayMode(Animation.PlayMode.NORMAL);
            walkRight.setPlayMode(Animation.PlayMode.NORMAL);
        }

        stateTime = 0f;
        currentFrame = walkRight.getKeyFrame(0);
    }
    public Rectangle getHitbox() {
        return hitbox;
    }

    @Override
    public boolean onMove() {
        return walk || run;
    }

    @Override
    public boolean isAttack() {
        return onAttack;
    }

    @Override
    public boolean canAttack() {
        return weapon != null && weapon.canAttack();
    }

    @Override
    public void resetAttack() {
        if(weapon != null){
            weapon.resetBulletCooldown();
        }
    }

    public Weapon getWeapon() {
        return weapon;
    }

    public void setPosition(float x, float y) {
        this.x = x;
        this.y = y;
        this.getHitbox().x = x + hitboxX;
        this.getHitbox().y = y;
    }

    public Rectangle getAttackHitbox() {
        Rectangle body = getHitbox();
        float range = this.getWeapon().getMeleeRange();

        if (direction == "left") {
            return new Rectangle(
                body.x - range,
                body.y,
                range,
                body.height
            );
        } else {
            return new Rectangle(
                body.x + body.width,
                body.y,
                range,
                body.height
            );
        }
    }

    public boolean isAlreadyHit() {
        return alreadyHit;
    }

    public void setAlreadyHit(boolean hit) {
        this.alreadyHit = hit;
    }

}

package com.mygdx.zombieshooter.entities.player;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Vector3;
import com.mygdx.zombieshooter.entities.Player;
import com.mygdx.zombieshooter.entities.enums.AttackType;
import com.mygdx.zombieshooter.entities.enums.State;
import com.mygdx.zombieshooter.world.GameMap;

public class Samourai extends Player {

    public Samourai() {
        super(100, 100, "Samurai/Idle.png", 6, 20000000, 80, 128, 128);

    }

    @Override
    protected void onStateChanged(State majState){

        switch (majState) {
            case IDLE:
                loadSheet("Samurai/Idle.png", 6);
                break;

            case RUN:
                loadSheet("Samurai/Run.png", 8);
                break;

            case WALK:
                loadSheet("Samurai/Walk.png", 9);
                break;

            case HURT:
                loadSheet("Samurai/Hurt.png", 3);
                break;

            case DEAD:
                loadSheet("Samurai/Dead.png", 6);
                break;

            case MELEE:
                loadSheet("Samurai/Attack_1.png",4); //coup de base
                break;

            case MELEE2:
                loadSheet("Samurai/Attack_2.png", 5); //coup fort
                break;

            case MELEE3:
                loadSheet("Samurai/Attack_3.png", 4); //coup moyen
                break;

            case PROTECT:
                loadSheet("Samurai/Protection.png", 2); //bouclier
                break;

            case JUMP:
                loadSheet("Samurai/Jump.png", 9);
                break;
        }
    }

    @Override
    protected void handleAttacks(float delta, OrthographicCamera camera, GameMap map) {

        if (Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {

            if (!canAttack() || getWeapon() == null) return;

            Vector3 mouse = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            camera.unproject(mouse);

            float originX = getX() + 20;
            float originY = getY() + 15;

            setState(State.MELEE);
            getWeapon().attack(this, originX, originY, mouse.x, mouse.y, AttackType.MELEE);

            onAttack = true;
            alreadyHit = false;
            attackTimer = 0.3f;
        }

        if (Gdx.input.isButtonJustPressed(Input.Buttons.RIGHT)) {

            if (!canAttack() || getWeapon() == null) return;

            Vector3 mouse = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            camera.unproject(mouse);

            float originX = getX() + 20;
            float originY = getY() + 15;

            boolean ctrl =
                Gdx.input.isKeyPressed(Input.Keys.CONTROL_LEFT) ||
                    Gdx.input.isKeyPressed(Input.Keys.CONTROL_RIGHT);

            if (ctrl) {

                setState(State.MELEE3);
                getWeapon().attack(this, originX, originY, mouse.x, mouse.y, AttackType.MELEE3);
                attackTimer = 0.5f;
            } else {

                setState(State.MELEE2);
                getWeapon().attack(this, originX, originY, mouse.x, mouse.y, AttackType.MELEE2);
                attackTimer = 0.6f;
            }

            onAttack = true;
            alreadyHit = false;
        }

        if (Gdx.input.isKeyPressed(Input.Keys.A)) {
            setState(State.PROTECT);

            onAttack = false;
            attackTimer = 0f;
        }
    }

}

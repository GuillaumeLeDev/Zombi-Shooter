package com.mygdx.zombieshooter.entities.weapon;

import com.mygdx.zombieshooter.entities.Weapon;
import com.mygdx.zombieshooter.entities.enums.AttackType;
import com.mygdx.zombieshooter.entities.interfaces.Attacker;
import com.mygdx.zombieshooter.ui.AudioManger;

import static com.badlogic.gdx.Input.VibrationType.HEAVY;

public class Katana extends Weapon {

    private AttackType attackType = AttackType.MELEE;

    private final int coupFaible = 30;
    private final int coupFort = 70;
    private final int coupSpecial = 50;

    private final int coupFaibleRange = 40;
    private final int coupFortRange = 45;
    private final int coupSpecialRange = 50;

    public Katana() {
        super(0, 0.1f, 15, 0.25f, 40);
    }

    @Override
    public void attack(Attacker attacker, float originX, float originY, float targetX, float targetY, AttackType type) {

        if (!canAttack()) return;

        switch (type) {
            case MELEE:
                attackType = AttackType.MELEE;
                resetMeleeCooldown();
                break;

            case MELEE2:
                attackType = AttackType.MELEE2;
                resetMeleeCooldown();
                break;

            case MELEE3:
                attackType = AttackType.MELEE3;
                resetMeleeCooldown();
                break;

            default:
                return;
        }
    }

    @Override
    public int getMeleeDamage() {
        switch (attackType) {
            case MELEE:
                return coupFaible;
            case MELEE2:
                return coupFort;
            case MELEE3:
                return coupSpecial;
            default:

                return super.getMeleeDamage();
        }
    }

    @Override
    public int getMeleeRange() {
        switch (attackType) {
            case MELEE2:
                return coupFaibleRange;
            case MELEE3:
                return coupFortRange;
            default:
                return coupSpecialRange;
        }
    }


}


package com.mygdx.zombieshooter.entities;

import com.mygdx.zombieshooter.entities.enums.State;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestZombieSuivie {

    @Test    public void testUpdate_whenEnemyDistance_moveToPlayer() {


        MockEnemy enemy = new MockEnemy(0, 0);

        float initialX = enemy.getX();


        enemy.update(1f, 100, 0,null);


        assertTrue(enemy.getX() > initialX,
        "Le zombie doit se déplacer en X");



        assertEquals(State.RUN, enemy.getState(),
            "Changement d'état du zombie en state en RUN");

        System.out.println("TestZombieSuivie : ok : Mouvement des zombies + changement d'état Run fonctionne");

    }
}

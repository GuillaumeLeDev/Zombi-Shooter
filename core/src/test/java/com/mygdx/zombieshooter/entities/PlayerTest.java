package com.mygdx.zombieshooter.entities;

import com.mygdx.zombieshooter.entities.enums.State;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PlayerTest {

    private static class TestPlayer extends Player {

        public TestPlayer() {
            super(0, 0, "fake.png", 1, 100, 100, 16, 24);
        }

        @Override
        protected void onStateChanged(State stateOk) {
        }

        @Override
        public void loadSheet(String path, int nbSprite) {
        }
    }

    @Test
    void takeDamage_healt() {
        Player player = new TestPlayer();

        player.takeDamage(30);

        assertEquals(70, player.getHealth());
        assertTrue(player.isAlive());
    }

    @Test
    void takeDamage_kill() {
        Player player = new TestPlayer();

        player.takeDamage(120);

        assertEquals(-20, player.getHealth());
        assertFalse(player.isAlive());
    }
}


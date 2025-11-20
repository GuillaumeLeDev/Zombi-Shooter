package com.mygdx.zombieshooter.logic;

import com.badlogic.gdx.math.Vector2;
import com.mygdx.zombieshooter.entities.Enemy;
import com.mygdx.zombieshooter.entities.enemy.Car;
import com.mygdx.zombieshooter.entities.enemy.SDF;
import com.mygdx.zombieshooter.entities.enemy.WereWolf;
import com.mygdx.zombieshooter.entities.enemy.ZombieWild;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ZombieSpawner {
    private final List<Vector2> spawnPoints = new ArrayList<>();
    private final Random random = new Random();
    private final List<Enemy> enemies = new ArrayList<>();

    private float spawnTimer = 0f;
    private final int maxZombies = 1;

    public ZombieSpawner() {
        initSpawnPoints();
    }

    public void spawnEnemy(String type) {
        Vector2 pos = getRandomSpawnPoint();

        switch (type) {
            case "zombie":
                enemies.add(new ZombieWild(pos.x, pos.y));
                break;

            case "homeless":
                enemies.add(new SDF(pos.x, pos.y));
                break;
        }
    }


    public List<Enemy> getZombies() {
        return enemies;
    }

    public void reset() {
        enemies.clear();
        spawnTimer = 0;
    }

    //Premier spawn
    private void initSpawnRandom() {
        for (int i = 0; i < 20; i++) {
            if (enemies.isEmpty()){
                spawnZombie();
            }
        }
    }

    // Points de spawn sur la map
    private void initSpawnPoints() {
        spawnPoints.add(new Vector2(100, 200));
        spawnPoints.add(new Vector2(150, 200));
        spawnPoints.add(new Vector2(400, 350));
        spawnPoints.add(new Vector2(700, 600));
    }

    // Varie les points de spawns
    private Vector2 getRandomSpawnPoint(){
        int index = random.nextInt(spawnPoints.size());
        return spawnPoints.get(index);
    }

    // Spawn Zombie
    public void spawnZombie(){
        Vector2 spawnPos = getRandomSpawnPoint();
        enemies.add(new ZombieWild(spawnPos.x, spawnPos.y));

    }

    // Vérifier que tous les zombies sont morts
    public boolean isAllZombiesDead() {
        for (Enemy z : enemies) {
            if (z.isAlive()) return false;
        }
        return true;
    }

    public void update(float delta) {


        if (delta <= 0) return;

        spawnTimer += delta;

        float spawnInterval = 2f;
        if (spawnTimer >= spawnInterval) {

            spawnTimer = 0f;
        }
    }
}



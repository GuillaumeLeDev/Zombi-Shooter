package com.mygdx.zombieshooter.logic;

import com.badlogic.gdx.math.Vector2;
import com.mygdx.zombieshooter.entities.Enemy;
import com.mygdx.zombieshooter.entities.enemy.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ZombieSpawner {
    private final List<Vector2> spawnPoints = new ArrayList<>();
    private final Random random = new Random();
    private final List<Enemy> enemies = new ArrayList<>();

    private float spawnTimer = 0f;
    private int maxZombies = 10;

    private String currentType;
    private int nbSpawn = 0;
    private int spawnedCount = 0;
    private float spawnInterval = 1f;

    public ZombieSpawner() {
        initSpawnPoints();
    }

    public void startWave(String type, int count){
        this.currentType = type;
        this.nbSpawn = count;
        this.spawnedCount = 0;
        this.spawnTimer = 0f;
    }

    public void spawnEnemy() {

        if (currentType==null)return;

        Vector2 pos = getRandomSpawnPoint();

        switch (currentType) {
            case "zombie":
                enemies.add(new ZombieWild(pos.x, pos.y));
                break;

            case "homeless":
                enemies.add(new SDF(pos.x, pos.y));
                spawnInterval = 0.75f;
                maxZombies = 30;
                break;

            case "werewolf":
                enemies.add(new WereWolf(pos.x, pos.y));
                spawnInterval = 0.75f;
                maxZombies = 20;
                break;
            case "car":
                enemies.add(new Car(pos.x, pos.y));
                spawnInterval = 0.75f;
                maxZombies = 20;
                break;
            case "yokai":
                enemies.add(new Yokai(pos.x, pos.y));
                spawnInterval = 0.75f;
                maxZombies = 20;
                break;
            case "minotaur":
                enemies.add(new Minotaur(pos.x, pos.y));
                spawnInterval = 0.75f;
                maxZombies = 20;
                break;
            case "skeleton":
                enemies.add(new Skeleton(pos.x, pos.y));
                spawnInterval = 0.75f;
                maxZombies = 20;
                break;
            }
        }


    public List<Enemy> getZombies() {
        return enemies;
    }

    public void reset() {
        enemies.clear();
        spawnTimer = 0;
        spawnedCount = 0;
        nbSpawn = 0;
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

    }

    // Vérifier que tous les zombies sont morts
    public boolean isAllZombiesDead() {

        if (spawnedCount < nbSpawn) return false;

        if (enemies.isEmpty()) return false;

        for (Enemy z : enemies) {
            if (z.isAlive()) return false;
        }
        return true;
    }

    public void update(float delta) {

        if (delta <= 0) return;

        if (spawnedCount >= nbSpawn) return;

        spawnTimer += delta;

        if (spawnTimer >= spawnInterval) {

            spawnTimer = 0f;

            int alive = 0;

            for (Enemy e : enemies) {
                if (e.isAlive()) alive++;
            }

            if (alive < maxZombies) {
                spawnEnemy();
                spawnedCount++;
            }
        }
    }
}

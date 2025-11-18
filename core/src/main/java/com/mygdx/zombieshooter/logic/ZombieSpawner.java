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
    private Random random = new Random();
    private final List<Enemy> enemies = new ArrayList<>();

    private float spawnTimer = 0f;
    private float spawnInterval = 2f; // un zombie toutes les 2 secondes
    private int maxZombies = 50;

    public ZombieSpawner() {
        initSpawnPoints();
        //initSpawnRandom(); Permet de créer des zombies dès le départ du jeu
    }

    public List<Enemy> getZombies() {
        return enemies;
    }

    public void setSpawnInterval(float interval) {
        this.spawnInterval = interval;
    }

    public void setMaxZombies(int maxZombies) {
        this.maxZombies = maxZombies;
    }

    //Premier spawn
    private void initSpawnRandom() {
        for (int i = 0; i < 20; i++) {
            if (enemies.size() < maxZombies){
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
        enemies.add(new SDF(spawnPos.x, spawnPos.y));
        enemies.add(new ZombieWild(spawnPos.x, spawnPos.y));
        enemies.add(new WereWolf(spawnPos.x, spawnPos.y));
        enemies.add(new Car(spawnPos.x, spawnPos.y));

    }

    public void update(float delta) {
        if (delta <= 0) return;

        spawnTimer += delta;

        if (spawnTimer >= spawnInterval) {

            spawnTimer = 0f;

            if (enemies.size() < maxZombies){
                spawnZombie();
            }
        }
    }
}



package com.mygdx.zombieshooter.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;

public class AudioManger {

    private static Sound riffleShot;

    private static Sound zombieAttack;
    private static Sound zombieHurt;
    private static Sound zombieDeath;

    private static Sound playerHurt;
    private static Sound playerDeath;

    private static Music backgroundMusic;

    public static void init(){
        riffleShot = Gdx.audio.newSound(Gdx.files.internal("coup_fusil.wav"));
        zombieAttack = Gdx.audio.newSound(Gdx.files.internal("minecraftZombie.wav"));
        zombieDeath = Gdx.audio.newSound(Gdx.files.internal("Zombie_death.ogg.mp3"));
        zombieHurt = Gdx.audio.newSound(Gdx.files.internal("Zombie_hurt2.ogg.mp3"));
    }

    public static void playRifleShot() {
        if (riffleShot != null) riffleShot.play(0.8f);  // volume 0.8
    }

    public static void playZombieHurt(){
        if(zombieHurt != null) zombieHurt.play(0.8f);
    }

    public static void playZombieAttack(){
        if(zombieAttack != null) zombieAttack.play(0.8f);
    }

    public static void playZombieDeath(){
        if(zombieDeath != null) zombieDeath.play(0.8f);
    }

    public static void dispose() {
        if (riffleShot != null) riffleShot.dispose();
    }


}

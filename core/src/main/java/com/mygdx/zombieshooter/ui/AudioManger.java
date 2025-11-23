package com.mygdx.zombieshooter.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;

import javax.sound.midi.Soundbank;

public class AudioManger {

    //Sound enemy :

        //Zombie :
        private static Sound zombieAttack;
        private static Sound zombieHurt;
        private static Sound zombieDeath;
        private static Sound zombieIDLE;
        private static Sound zombieRun;

        //SDF
        private static Sound SDFAttack;
        private static Sound SDFHurt;
        private static Sound SDFDeath;
        private static Sound SDFIDLE;
        private static Sound SDFRun;

        //WereWolf
        private static Sound wolfAttack;
        private static Sound wolfHurt;
        private static Sound wolfDeath;
        private static Sound wolfIDLE;
        private static Sound wolfRun;


    //Sound weapon
    private static Sound riffleShot;
    private static Sound thompsonShoot;

        //Katana
        private static Sound katanaMoyen;
        private static Sound katanaFort;
        private static Sound katanaFaible;


    //Sound player
    private static Sound playerHurt;
    private static Sound playerAttack;
    private static Sound playerBreath;

    //Sound game
    private static Music backgroundMusic;


    public static void init(){

        //Weapon
            //AssaultRife
            riffleShot = Gdx.audio.newSound(Gdx.files.internal("sound/Weapon sound/AssaultRife/coup_fusil.wav"));
            thompsonShoot = Gdx.audio.newSound(Gdx.files.internal("sound/Weapon sound/Thompson/shoot.wav"));

            //Katana
            katanaMoyen = Gdx.audio.newSound(Gdx.files.internal("sound/Weapon sound/Katana/coup_moyen.wav"));
            katanaFaible = Gdx.audio.newSound(Gdx.files.internal("sound/Weapon sound/Katana/coup_faible.wav"));
            katanaFort = Gdx.audio.newSound(Gdx.files.internal("sound/Weapon sound/Katana/coup_fort.wav"));

        //Enemy
            //Zombie
            zombieAttack = Gdx.audio.newSound(Gdx.files.internal("sound/Enemy sound/Zombie/minecraftZombie.wav"));
            zombieDeath = Gdx.audio.newSound(Gdx.files.internal("sound/Enemy sound/Zombie/Zombie_death.ogg.wav"));
            zombieHurt = Gdx.audio.newSound(Gdx.files.internal("sound/Enemy sound/Zombie/Zombie_hurt2.ogg.wav"));
            zombieRun = Gdx.audio.newSound(Gdx.files.internal("sound/Enemy sound/Zombie/Zombie_step3.ogg.wav"));
            zombieIDLE = Gdx.audio.newSound(Gdx.files.internal("sound/Enemy sound/Zombie/Zombie_idle3.ogg.wav"));

            //SDF
            SDFAttack = Gdx.audio.newSound(Gdx.files.internal("sound/Enemy sound/SDF/sdf_attack.wav"));
            SDFIDLE = Gdx.audio.newSound(Gdx.files.internal("sound/Enemy sound/SDF/sdf_idle.wav"));
            SDFDeath = Gdx.audio.newSound(Gdx.files.internal("sound/Enemy sound/SDF/sdf_dead.wav"));
            SDFRun = Gdx.audio.newSound(Gdx.files.internal("sound/Enemy sound/SDF/sdf_run.wav"));
            SDFHurt = Gdx.audio.newSound(Gdx.files.internal("sound/Enemy sound/SDF/sdf_hurt.wav"));

            //WereWolf
            wolfHurt = Gdx.audio.newSound(Gdx.files.internal("sound/Enemy sound/wereWolf/loup_hurt.mp3"));


        //Player
        playerHurt = Gdx.audio.newSound(Gdx.files.internal("sound/Player sound/player_hurt.wav"));

        playerAttack = Gdx.audio.newSound(Gdx.files.internal("sound/Player sound/attack.wav"));
        playerBreath = Gdx.audio.newSound(Gdx.files.internal("sound/Player sound/respirer.wav"));
    }

    //Weapon
        public static void playRifleShot() {
            if (riffleShot != null) riffleShot.play(0.6f);  // volume 0.8
        }
        public static void playThompsonShoot(){
            if(thompsonShoot != null) thompsonShoot.play(0.6f);
        }

        //Katana
        public static void playKatanaMoyen() {
            if (katanaMoyen != null) katanaMoyen.play(0.8f);  // volume 0.8
        }
        public static void playKatanaFaible() {
            if (katanaFaible != null) katanaFaible.play(0.8f);  // volume 0.8
        }
        public static void playKatanaFort() {
            if (katanaFort != null) katanaFort.play(0.8f);  // volume 0.8
        }

    //Enemy
        //Zombie
        public static void playZombieHurt(){
            if(zombieHurt != null) zombieHurt.play(0.8f);
        }
        public static void playZombieAttack(){
            if(zombieAttack != null) zombieAttack.play(0.8f);
        }
        public static void playZombieDeath(){
            if(zombieDeath != null) zombieDeath.play(0.8f);
        }
        public static void playZombieRun(){
            if(zombieRun != null) zombieRun.play(0.8f);
        }
        public static void playZombieIDLE(){
            if(zombieIDLE != null) zombieIDLE.play(0.8f);
        }

        //SDF
        public static void playSdfHurt(){
            if(SDFHurt != null) SDFHurt.play(0.8f);
        }
        public static void playSdfDead(){
            if(SDFDeath != null) SDFDeath.play(0.8f);
        }
        public static void playSdfIDLE(){
            if(SDFIDLE != null) SDFIDLE.play(0.8f);
        }
        public static void playSdfRun(){
            if(SDFRun != null) SDFRun.play(0.8f);
        }
        public static void playSdfAttack(){
            if(SDFAttack != null) SDFAttack.play(0.8f);
        }

        //Loup


    //Player
    public static void playPlayerHurt(){
        if(playerHurt != null) playerHurt.play(0.8f);
    }
    public static void playPlayerAttack(){
        if(playerAttack != null) playerAttack.play(0.8f);
    }
    public static void playPlayerBreath(){
        if(playerBreath != null) playerBreath.play(0.8f);
    }

    public static void dispose() {
        if (riffleShot != null) riffleShot.dispose();
        if(zombieDeath != null) zombieDeath.dispose();
        if(zombieAttack != null) zombieAttack.dispose();
        if(zombieHurt != null) zombieHurt.dispose();
        if(playerHurt != null) playerHurt.dispose();
        if(playerAttack != null) playerAttack.dispose();
        if(playerBreath != null) playerBreath.dispose();

    }
}

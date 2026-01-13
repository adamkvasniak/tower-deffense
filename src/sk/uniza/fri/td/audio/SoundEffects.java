package sk.uniza.fri.td.audio;

import fri.shapesge.SoundEffect;
import sk.uniza.fri.td.entities.EnemyType;

/**
 * Spravuje všetky krátke zvukové efekty v hre.
 * SoundEffects:
 * - prehráva zvuky veží
 * - prehráva chybové zvuky
 * - prehráva zvuky smrti nepriateľov
 */
public class SoundEffects {

    private final SoundEffect towerPlaced;
    private final SoundEffect towerShot;
    private final SoundEffect error;

    private final SoundEffect lightDead;
    private final SoundEffect armoredDead;
    private final SoundEffect bossDead;

    /**
     * Vytvorí a načíta všetky zvukové efekty hry.
     */
    public SoundEffects() {
        this.towerPlaced = new SoundEffect("sounds/tower_spawn.wav");
        this.towerShot = new SoundEffect("sounds/tower_shot.wav");
        this.error = new SoundEffect("sounds/error.wav");

        this.lightDead = new SoundEffect("sounds/light_dead.wav");
        this.armoredDead = new SoundEffect("sounds/armored_dead.wav");
        this.bossDead = new SoundEffect("sounds/boss_dead.wav");
    }

    /**
     * Prehrá zvuk úspešného umiestnenia veže.
     */
    public void playTowerPlaced() {
        this.towerPlaced.play();
    }

    /**
     * Prehrá zvuk výstrelu veže.
     */
    public void playTowerShot() {
        this.towerShot.play();
    }

    /**
     * Prehrá chybový zvuk.
     */
    public void playError() {
        this.error.play();
    }

    /**
     * Prehrá zvuk zásahu nepriateľa.
     *
     * @param type typ zasiahnutého nepriateľa
     */
    public void playEnemyHit(EnemyType type) {
        // momentálne neimplementované
        return;
    }

    /**
     * Prehrá zvuk smrti nepriateľa podľa jeho typu.
     *
     * @param type typ zabitého nepriateľa
     */
    public void playEnemyDeath(EnemyType type) {
        switch (type) {
            case LIGHT -> this.lightDead.play();
            case ARMORED -> this.armoredDead.play();
            case BOSS -> this.bossDead.play();
        }
    }

    /**
     * Prehrá zvuk kliknutia na tlačidlo.
     */
    public void playButtonClick() {
        // zatiaľ neimplementované
    }
}
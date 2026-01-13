package sk.uniza.fri.td.audio;

import fri.shapesge.SoundEffect;

/**
 * Riadi prehrávanie hudby na pozadí.
 * MusicController:
 * - spúšťa tematickú hudbu podľa stavu hry
 * - zabezpečuje opakované prehrávanie skladby
 * - umožňuje globálne zapnutie/vypnutie hudby
 */
public class MusicController {

    private SoundEffect currentMusic;
    private boolean enabled;

    /**
     * Vytvorí ovládač hudby.
     * Hudba je štandardne povolená.
     */
    public MusicController() {
        this.enabled = true;
    }

    /**
     * Spustí hlavnú hernú hudbu.
     */
    public void startMainTheme() {
        this.startMusic("sounds/music_main.wav");
    }

    /**
     * Spustí hudbu v menu.
     */
    public void startMenuTheme() {
        this.startMusic("sounds/music_menu.wav");
    }

    /**
     * Spustí hudbu po ukončení hry.
     */
    public void startGameOverTheme() {
        this.startMusic("sounds/game_over.wav");
    }

    /**
     * Spustí prehrávanie hudby zo zadaného súboru.
     *
     * @param path cesta k zvukovému súboru
     */
    private void startMusic(String path) {
        if (!this.enabled) {
            return;
        }

        this.currentMusic = new SoundEffect(path);
        this.currentMusic.play();
    }

    /**
     * Aktualizuje stav prehrávania hudby.
     * Musí byť volaná pravidelne v hernej slučke.
     * Zabezpečuje plynulé opakovanie skladby.
     */
    public void update() {
        if (!this.enabled || this.currentMusic == null) {
            return;
        }

        if (!this.currentMusic.isPlaying()) {
            this.currentMusic.play();
        }
    }
}
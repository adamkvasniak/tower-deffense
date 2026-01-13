package sk.uniza.fri.td.audio;

/**
 * Centrálna trieda pre správu zvuku v hre.
 * AudioManager:
 * - koordinuje hudbu a zvukové efekty
 * - poskytuje jednoduché rozhranie pre herné udalosti
 * - oddeľuje hernú logiku od audio logiky
 */
public class AudioManager {

    private final MusicController musicController;
    private final SoundEffects soundEffects;

    /**
     * Vytvorí audio manažér a inicializuje hudbu aj zvukové efekty.
     */
    public AudioManager() {
        this.musicController = new MusicController();
        this.soundEffects = new SoundEffects();
    }

    // ===== HUDOBNÉ UDALOSTI =====

    /**
     * Reaguje na spustenie hry.
     * Spustí hlavnú hernú hudbu.
     */
    public void onGameStarted() {
        this.musicController.startMainTheme();
    }

    /**
     * Reaguje na ukončenie hry.
     * Spustí hudbu po prehre.
     */
    public void onGameOver() {
        this.musicController.startGameOverTheme();
    }

    /**
     * Vráti správcu zvukových efektov.
     *
     * @return objekt SoundEffects
     */
    public SoundEffects getSounds() {
        return this.soundEffects;
    }

    /**
     * Aktualizuje stav hudby.
     * Musí byť volaná každý frame.
     */
    public void update() {
        this.musicController.update();
    }

    // ===== ZVUKOVÉ UDALOSTI =====

    /**
     * Spracuje udalosť umiestnenia veže.
     *
     * @param success true, ak bola veža úspešne umiestnená
     */
    public void towerPlaced(boolean success) {
        if (!success) {
            this.soundEffects.playError();
            return;
        }

        this.soundEffects.playTowerPlaced();
    }
}
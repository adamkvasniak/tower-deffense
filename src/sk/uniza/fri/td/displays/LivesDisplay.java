package sk.uniza.fri.td.displays;

import fri.shapesge.Image;
import sk.uniza.fri.td.systems.LivesSystem;

/**
 * UI komponent zobrazujúci životy hráča pomocou ikon sŕdc.
 * Trieda:
 * - iba číta stav LivesSystem
 * - vizuálne aktualizuje počet životov
 * - nemení hernú logiku
 */
public class LivesDisplay {

    private static final int START_X = 830;
    private static final int Y = 100;
    private static final int SPACING = 36;

    private static final String FULL_HEART = "images/heart_full.png";
    private static final String EMPTY_HEART = "images/heart_empty.png";

    private final LivesSystem lives;
    private final Image[] hearts;

    /**
     * Vytvorí UI komponent pre zobrazenie životov hráča.
     *
     * @param lives systém životov hráča
     */
    public LivesDisplay(LivesSystem lives) {
        this.lives = lives;
        this.hearts = new Image[3];

        for (int i = 0; i < this.hearts.length; i++) {
            this.hearts[i] = new Image(
                    FULL_HEART,
                    START_X + i * SPACING,
                    Y
            );
            this.hearts[i].makeVisible();
        }

        this.update();
    }

    /**
     * Aktualizuje zobrazenie životov.
     * Musí byť volaná každý frame.
     */
    public void update() {
        int currentLives = this.lives.getLives();

        for (int i = 0; i < this.hearts.length; i++) {
            if (i < currentLives) {
                this.hearts[i].changeImage(FULL_HEART);
            } else {
                this.hearts[i].changeImage(EMPTY_HEART);
            }
        }
    }
}
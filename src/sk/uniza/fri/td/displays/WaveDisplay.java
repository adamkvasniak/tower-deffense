package sk.uniza.fri.td.displays;

import fri.shapesge.FontStyle;
import fri.shapesge.TextBlock;
import sk.uniza.fri.td.systems.WaveSystem;

/**
 * UI komponent zobrazujúci aktuálne číslo vlny.
 * Trieda je len na čítanie:
 * - nemení stav WaveSystem
 * - iba zobrazuje aktuálnu vlnu
 */
public class WaveDisplay {

    private static final int X = 900;
    private static final int Y = 40;

    private final WaveSystem waves;
    private final TextBlock text;

    /**
     * Vytvorí UI komponent pre zobrazenie vlny.
     *
     * @param waves systém vĺn hry
     */
    public WaveDisplay(WaveSystem waves) {
        this.waves = waves;

        this.text = new TextBlock("", X, Y);
        this.text.changeColor("white");
        this.text.changeFont("Serif", FontStyle.BOLD, 22);
        this.text.makeVisible();
        this.update();
    }

    /**
     * Aktualizuje zobrazenie čísla vlny.
     * Musí byť volaná každý frame.
     */
    public void update() {
        this.text.changeText("Wave: " + this.waves.getCurrentWave());
    }
}
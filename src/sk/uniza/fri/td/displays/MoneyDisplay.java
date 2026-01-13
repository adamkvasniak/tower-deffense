package sk.uniza.fri.td.displays;

import fri.shapesge.FontStyle;
import fri.shapesge.Image;
import fri.shapesge.TextBlock;
import sk.uniza.fri.td.economy.EconomySystem;

/**
 * UI komponent zobrazujúci aktuálny stav peňazí hráča.
 * Trieda:
 * - iba číta stav EconomySystem
 * - nikdy nemení ekonomiku
 * - slúži výhradne na vizuálnu prezentáciu
 */
public class MoneyDisplay {

    private static final int X = 930;
    private static final int Y = 190;

    private final EconomySystem economy;
    private final TextBlock text;
    private final Image coins;

    /**
     * Vytvorí UI komponent pre zobrazenie peňazí.
     *
     * @param economy ekonomický systém hráča
     */
    public MoneyDisplay(EconomySystem economy) {
        this.economy = economy;

        this.coins = new Image("images/money.png", X - 80, Y - 50);
        this.text = new TextBlock("xxxxx", X, Y);

        this.text.changeColor("white");

        this.text.makeVisible();
        this.coins.makeVisible();
        this.update();
    }

    /**
     * Aktualizuje zobrazenie peňazí.
     * Musí byť volaná každý frame.
     */
    public void update() {
        this.text.changeColor("white");
        this.text.changeFont("Serif", FontStyle.BOLD, 30);
        this.text.changeText("" + this.economy.getMoney());
    }
}
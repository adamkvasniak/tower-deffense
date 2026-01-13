package sk.uniza.fri.td.world;

import fri.shapesge.Image;

/**
 * Reprezentuje jednu dlaždicu hernej mapy.
 * Dlaždica:
 * - má pevnú pozíciu v mriežke
 * - má typ (tráva, cesta, blokovaná)
 * - môže obsahovať vežu
 * - stará sa o svoju vizuálnu reprezentáciu
 */
public class Tile {

    private final int row;
    private final int col;
    private final int tileSize;
    private final String baseImagePath;
    private final int x;
    private final int y;

    private final TileType type;
    private boolean hasTower;

    // vizuálna reprezentácia dlaždice
    private final Image image;

    /**
     * Vytvorí novú dlaždicu na danej pozícii s daným typom.
     *
     * @param row       riadok v mriežke
     * @param col       stĺpec v mriežke
     * @param tileSize  veľkosť dlaždice v pixeloch
     * @param type      typ dlaždice
     */
    public Tile(int row, int col, int tileSize, TileType type) {
        this.row = row;
        this.col = col;
        this.tileSize = tileSize;
        this.type = type;

        this.x = this.col * this.tileSize;
        this.y = this.row * this.tileSize;

        this.hasTower = false;
        this.baseImagePath = this.type.getRandomImagePath();
        this.image = new Image(this.baseImagePath, this.x, this.y);
        this.image.makeVisible();
    }

    // ===== STAV DLAŽDICE =====

    /**
     * Vráti typ dlaždice.
     *
     * @return typ dlaždice
     */
    public TileType getType() {
        return this.type;
    }

    /**
     * Zistí, či sa na dlaždici nachádza veža.
     *
     * @return true, ak dlaždica obsahuje vežu
     */
    public boolean hasTower() {
        return this.hasTower;
    }

    /**
     * Nastaví, či sa na dlaždici nachádza veža.
     *
     * @param hasTower true, ak sa na dlaždici nachádza veža
     */
    public void setHasTower(boolean hasTower) {
        this.hasTower = hasTower;
    }

    /**
     * Vráti index riadku dlaždice v mriežke.
     *
     * @return riadok dlaždice
     */
    public int getRow() {
        return this.row;
    }

    /**
     * Vráti index stĺpca dlaždice v mriežke.
     *
     * @return stĺpec dlaždice
     */
    public int getCol() {
        return this.col;
    }

    // ===== VIZUÁL =====

    /**
     * Zvýrazní alebo zruší zvýraznenie dlaždice.
     *
     * @param enabled true pre zapnutie zvýraznenia
     */
    public void highlight(boolean enabled) {
        if (enabled) {
            this.image.changeImage("images/highlight.png");
        } else {
            this.image.changeImage(this.baseImagePath);
        }
    }

    /**
     * Vráti veľkosť dlaždice v pixeloch.
     *
     * @return veľkosť dlaždice
     */
    public int getSize() {
        return this.tileSize;
    }
}
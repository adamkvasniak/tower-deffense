package sk.uniza.fri.td.entities;

import fri.shapesge.Image;
import sk.uniza.fri.td.world.Tile;

/**
 * Reprezentuje obrannú vežu umiestnenú na hernej mape.

 * Veža:
 * - je umiestnená na jednej dlaždici
 * - má dosah, poškodenie a rýchlosť streľby
 * - dokáže strieľať na nepriateľov v dosahu
 */
public class Tower {

    private final Tile tile;

    // štatistiky veže
    private final int range;
    private final int damage;
    private final double fireRate;

    // časovanie streľby
    private long lastShotTime;

    // vizuálna reprezentácia
    private final Image image;

    /**
     * Vytvorí novú vežu na zadanej dlaždici s danými parametrami.
     *
     * @param tile     dlaždica, na ktorej je veža umiestnená
     * @param range    dosah veže v pixeloch
     * @param damage   poškodenie veže
     * @param fireRate rýchlosť streľby (strely za sekundu)
     */
    public Tower(Tile tile, int range, int damage, double fireRate) {
        this.tile = tile;
        this.range = range;
        this.damage = damage;
        this.fireRate = fireRate;

        this.lastShotTime = 0;

        int x = this.tile.getCol() * this.tile.getSize();
        int y = this.tile.getRow() * this.tile.getSize();

        this.image = new Image("images/tower.png", x, y);
        this.image.makeVisible();

        this.tile.setHasTower(true);
    }

    // ===== LOGIKA VEŽE =====

    /**
     * Zistí, či môže veža v danom momente vystreliť.
     *
     * @return true, ak je streľba možná
     */
    public boolean canShoot() {
        long now = System.nanoTime();
        long cooldownNs = (long) (1_000_000_000L / this.fireRate);
        return now - this.lastShotTime >= cooldownNs;
    }

    /**
     * Zaznamená čas posledného výstrelu.
     */
    public void recordShot() {
        this.lastShotTime = System.nanoTime();
    }

    // ===== GETTERY =====

    /**
     * Vráti dosah veže.
     *
     * @return dosah v pixeloch
     */
    public int getRange() {
        return this.range;
    }

    /**
     * Vráti poškodenie veže.
     *
     * @return poškodenie
     */
    public int getDamage() {
        return this.damage;
    }

    /**
     * Vráti rýchlosť streľby veže.
     *
     * @return rýchlosť streľby
     */
    public double getFireRate() {
        return this.fireRate;
    }

    /**
     * Vráti dlaždicu, na ktorej je veža umiestnená.
     *
     * @return dlaždica veže
     */
    public Tile getTile() {
        return this.tile;
    }

    /**
     * Vráti x-ovú súradnicu stredu veže.
     *
     * @return x-ová súradnica stredu
     */
    public int getCenterX() {
        return this.tile.getCol() * this.tile.getSize() + this.tile.getSize() / 2;
    }

    /**
     * Vráti y-ovú súradnicu stredu veže.
     *
     * @return y-ová súradnica stredu
     */
    public int getCenterY() {
        return this.tile.getRow() * this.tile.getSize() + this.tile.getSize() / 2;
    }

    // ===== ODSTRÁNENIE VEŽE =====

    /**
     * Odstráni vežu z hry a uvoľní dlaždicu.
     */
    public void destroy() {
        this.image.makeInvisible();
        this.tile.setHasTower(false);
    }
}
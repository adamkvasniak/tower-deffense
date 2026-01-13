package sk.uniza.fri.td.entities;

import fri.shapesge.Image;

/**
 * Reprezentuje projektil vystrelený vežou na nepriateľa.
 * Projektil:
 * - sleduje konkrétny cieľ
 * - pohybuje sa smerom k nemu
 * - aplikuje poškodenie pri zásahu
 */
public class Projectile {

    private final Enemy target;
    private final int damage;
    private final double speed;

    private double x;
    private double y;

    private final Image image;
    private boolean alive;

    private static final int SIZE = 16;
    private static final double HIT_RADIUS = 20;

    /**
     * Vytvorí nový projektil smerujúci na zadaného nepriateľa.
     *
     * @param startX počiatočná x-ová súradnica
     * @param startY počiatočná y-ová súradnica
     * @param target cieľový nepriateľ
     * @param damage poškodenie projektilu
     */
    public Projectile(int startX, int startY, Enemy target, int damage) {
        this.target = target;
        this.damage = damage;
        this.speed = 100;

        this.x = startX;
        this.y = startY;

        this.alive = true;

        this.image = new Image("images/projectile.png", 0, 0);
        this.image.makeVisible();
        this.updateImagePosition();
    }

    /**
     * Aktualizuje stav projektilu.
     *
     * @param deltaTime čas od poslednej aktualizácie v sekundách
     * @return výsledok zásahu projektilu
     */
    public DamageResult update(double deltaTime) {

        if (!this.alive) {
            return DamageResult.NONE;
        }

        if (!this.target.isTargetable()) {
            this.destroy();
            return DamageResult.NONE;
        }

        double dx = this.target.getX() - this.x;
        double dy = this.target.getY() - this.y;
        double distance = Math.sqrt(dx * dx + dy * dy);

        if (distance <= HIT_RADIUS) {
            DamageResult result = this.target.takeDamage(this.damage);
            this.destroy();
            return result;
        }

        double dirX = dx / distance;
        double dirY = dy / distance;

        this.x += dirX * this.speed * deltaTime;
        this.y += dirY * this.speed * deltaTime;

        this.updateImagePosition();
        return DamageResult.NONE;
    }

    /**
     * Aktualizuje pozíciu obrázka projektilu.
     */
    private void updateImagePosition() {
        this.image.changePosition(
                (int) (this.x - SIZE / 2),
                (int) (this.y - SIZE / 2)
        );
    }

    /**
     * Zničí projektil a odstráni ho z hry.
     */
    private void destroy() {
        this.alive = false;
        this.image.makeInvisible();
    }

    /**
     * Vráti odmenu za zabitie cieľového nepriateľa.
     *
     * @return hodnota odmeny
     */
    public int getBounty() {
        return this.target.getBounty();
    }

    /**
     * Vráti typ cieľového nepriateľa.
     *
     * @return typ nepriateľa
     */
    public EnemyType getTargetType() {
        return this.target.getType();
    }

    /**
     * Zistí, či je projektil stále aktívny.
     *
     * @return true, ak je projektil aktívny
     */
    public boolean isAlive() {
        return this.alive;
    }
}
package sk.uniza.fri.td.entities;

import fri.shapesge.Image;
import sk.uniza.fri.td.world.Path;

/**
 * Abstraktná základná trieda pre všetkých nepriateľov.
 * Enemy:
 * - pohybuje sa po ceste
 * - prijíma poškodenie
 * - prechádza stavmi životného cyklu
 * Nezodpovedá za:
 * - ekonomiku
 * - zvuky
 * - vytváranie iných entít
 */
public abstract class Enemy {

    private double health;
    private final double speed;
    private final double armor;
    private boolean leaked;
    private double x;
    private double y;

    private final Image image;
    private final Path path;
    private int pathIndex;

    private final int spriteWidth;
    private final int spriteHeight;

    private final EnemyType type;
    private final int bounty;

    private EnemyState state;

    private static final double DEATH_DURATION = 1.5;
    private double deathTimer;

    private final String deathImagePath;

    /**
     * Vytvorí nepriateľa so zadanými parametrami.
     *
     * @param type           typ nepriateľa
     * @param bounty         odmena za zabitie
     * @param path           cesta pohybu
     * @param imagePath      obrázok počas života
     * @param deathImagePath obrázok počas smrti
     * @param health         zdravie
     * @param speed          rýchlosť pohybu
     * @param armor          brnenie
     * @param spriteWidth    šírka sprite
     * @param spriteHeight   výška sprite
     */
    public Enemy(
            EnemyType type,
            int bounty,
            Path path,
            String imagePath,
            String deathImagePath,
            double health,
            double speed,
            double armor,
            int spriteWidth,
            int spriteHeight
    ) {
        this.type = type;
        this.bounty = bounty;
        this.path = path;
        this.health = health;
        this.speed = speed;
        this.armor = armor;
        this.spriteWidth = spriteWidth;
        this.spriteHeight = spriteHeight;
        this.deathImagePath = deathImagePath;

        this.state = EnemyState.ALIVE;
        this.leaked = false;
        this.deathTimer = 0;

        Path.Point start = this.path.get(0);
        this.x = start.getX();
        this.y = start.getY();
        this.pathIndex = 1;

        this.image = new Image(imagePath, 0, 0);
        this.image.makeVisible();
        this.updateImagePosition();
    }

    /**
     * Aktualizuje stav nepriateľa.
     *
     * @param deltaTime čas od poslednej aktualizácie
     */
    public void update(double deltaTime) {

        if (this.state == EnemyState.ALIVE) {
            this.walk(deltaTime);
            this.updateImagePosition();
            return;
        }

        if (this.state == EnemyState.DYING) {
            this.deathTimer -= deltaTime;
            if (this.deathTimer <= 0) {
                this.state = EnemyState.REMOVED;
                this.image.makeInvisible();
            }
        }
    }

    /**
     * Pohyb nepriateľa po ceste.
     */
    protected void walk(double deltaTime) {
        if (this.pathIndex >= this.path.length()) {
            this.reachedEnd();
            return;
        }

        Path.Point target = this.path.get(this.pathIndex);

        double dx = target.getX() - this.x;
        double dy = target.getY() - this.y;
        double distance = Math.sqrt(dx * dx + dy * dy);

        double step = this.speed * deltaTime;

        if (distance <= step) {
            this.x = target.getX();
            this.y = target.getY();
            this.pathIndex++;
            return;
        }

        this.x += (dx / distance) * step;
        this.y += (dy / distance) * step;
    }

    /**
     * Aktualizuje pozíciu obrázka nepriateľa.
     */
    protected void updateImagePosition() {
        this.image.changePosition(
                (int) (this.x - this.spriteWidth / 2.0),
                (int) (this.y - this.spriteHeight / 2.0)
        );
    }

    /**
     * Aplikuje poškodenie nepriateľovi.
     *
     * @param damage surové poškodenie
     * @return výsledok zásahu
     */
    public DamageResult takeDamage(double damage) {
        if (this.state != EnemyState.ALIVE) {
            return DamageResult.NONE;
        }

        double effectiveDamage = Math.max(0, damage - this.armor);
        this.health -= effectiveDamage;

        if (this.health <= 0) {
            this.die();
            return DamageResult.KILLED;
        }

        return DamageResult.HIT;
    }

    /**
     * Spustí proces smrti nepriateľa.
     */
    protected void die() {
        this.state = EnemyState.DYING;
        this.deathTimer = DEATH_DURATION;
        this.image.changeImage(this.deathImagePath);
    }

    /**
     * Spracuje únik nepriateľa z mapy.
     */
    protected void reachedEnd() {
        this.leaked = true;
        this.state = EnemyState.REMOVED;
        this.image.makeInvisible();
    }

    /**
     * Zistí, či nepriateľ unikol.
     *
     * @return true, ak unikol
     */
    public boolean hasLeaked() {
        return this.leaked;
    }

    /**
     * Vráti typ nepriateľa.
     *
     * @return typ nepriateľa
     */
    public EnemyType getType() {
        return this.type;
    }

    /**
     * Vráti odmenu za zabitie.
     *
     * @return hodnota odmeny
     */
    public int getBounty() {
        return this.bounty;
    }

    /**
     * Vráti aktuálny stav nepriateľa.
     *
     * @return stav nepriateľa
     */
    public EnemyState getState() {
        return this.state;
    }

    /**
     * Zistí, či je možné nepriateľa cieliť.
     *
     * @return true, ak je cieľ aktívny
     */
    public boolean isTargetable() {
        return this.state == EnemyState.ALIVE;
    }

    /**
     * Zistí, či má byť nepriateľ odstránený.
     *
     * @return true, ak je odstrániteľný
     */
    public boolean isRemovable() {
        return this.state == EnemyState.REMOVED;
    }

    /**
     * Vráti x-ovú súradnicu nepriateľa.
     *
     * @return x-ová súradnica
     */
    public double getX() {
        return this.x;
    }

    /**
     * Vráti y-ovú súradnicu nepriateľa.
     *
     * @return y-ová súradnica
     */
    public double getY() {
        return this.y;
    }
}
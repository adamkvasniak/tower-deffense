package sk.uniza.fri.td.systems;

import sk.uniza.fri.td.audio.SoundEffects;
import sk.uniza.fri.td.economy.EconomySystem;
import sk.uniza.fri.td.entities.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Zabezpečuje zameriavanie nepriateľov a streľbu veží.
 * Systém:
 * - vyberá ciele pre veže
 * - vytvára projektily
 * - spracováva zásahy a zabitia
 * - udeľuje ekonomické odmeny
 */
public class TargetingSystem {

    private final List<Tower> towers;
    private final List<Enemy> enemies;
    private final List<Projectile> projectiles;
    private final SoundEffects sounds;
    private final EconomySystem economy;

    /**
     * Vytvorí systém zameriavania.
     *
     * @param towers   zoznam veží v hre
     * @param enemies  zoznam nepriateľov v hre
     * @param sounds   zvukové efekty
     * @param economy  ekonomický systém hráča
     */
    public TargetingSystem(
            List<Tower> towers,
            List<Enemy> enemies,
            SoundEffects sounds,
            EconomySystem economy
    ) {
        this.towers = towers;
        this.enemies = enemies;
        this.projectiles = new ArrayList<>();
        this.sounds = sounds;
        this.economy = economy;
    }

    /**
     * Aktualizuje zameriavanie, streľbu veží a pohyb projektilov.
     *
     * @param deltaTime čas od poslednej aktualizácie v sekundách
     */
    public void update(double deltaTime) {

        // ===== STREĽBA VEŽÍ =====
        for (Tower tower : this.towers) {
            if (!tower.canShoot()) {
                continue;
            }

            Enemy target = this.findTarget(tower);
            if (target != null) {
                int startX = tower.getCenterX();
                int startY = tower.getTile().getRow() * tower.getTile().getSize();

                this.projectiles.add(new Projectile(
                        startX,
                        startY,
                        target,
                        tower.getDamage()
                ));

                this.sounds.playTowerShot();
                tower.recordShot();
            }
        }

        // ===== PROJEKTILY =====
        Iterator<Projectile> iterator = this.projectiles.iterator();
        while (iterator.hasNext()) {
            Projectile projectile = iterator.next();
            DamageResult result = projectile.update(deltaTime);

            if (result == DamageResult.HIT) {
                this.sounds.playEnemyHit(projectile.getTargetType());
            }

            if (result == DamageResult.KILLED) {
                this.sounds.playEnemyDeath(projectile.getTargetType());
                this.economy.earn(projectile.getBounty());
            }

            if (!projectile.isAlive()) {
                iterator.remove();
            }
        }
    }

    // ===== ZAMERIAVANIE =====

    private Enemy findTarget(Tower tower) {
        Enemy closest = null;
        double minDist = Double.MAX_VALUE;

        for (Enemy enemy : this.enemies) {
            if (!enemy.isTargetable()) {
                continue;
            }

            double dx = enemy.getX() - tower.getCenterX();
            double dy = enemy.getY() - tower.getCenterY();
            double dist = Math.sqrt(dx * dx + dy * dy);

            if (dist <= tower.getRange() && dist < minDist) {
                minDist = dist;
                closest = enemy;
            }
        }

        return closest;
    }
}
package sk.uniza.fri.td.entities;

import sk.uniza.fri.td.world.Path;

/**
 * Reprezentuje boss nepriateľa.
 * BossEnemy:
 * - má vysoké zdravie a brnenie
 * - je pomalší, ale veľmi odolný
 * - poskytuje vysokú odmenu po zabití
 */
public class BossEnemy extends Enemy {

    /**
     * Vytvorí boss nepriateľa pohybujúceho sa po zadanej ceste.
     *
     * @param path cesta, po ktorej sa boss pohybuje
     */
    public BossEnemy(Path path) {
        super(
                EnemyType.BOSS,
                100,
                path,
                "images/enemy_boss.png",
                "images/boss_dead.png",
                500,
                110,
                10,
                60,
                60
        );
    }
}
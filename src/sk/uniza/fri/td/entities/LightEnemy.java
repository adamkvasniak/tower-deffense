package sk.uniza.fri.td.entities;

import sk.uniza.fri.td.world.Path;

/**
 * Reprezentuje ľahkého nepriateľa.

 * LightEnemy:
 * - má nízke zdravie
 * - nemá brnenie
 * - je rýchly
 * - poskytuje malú odmenu po zabití
 */
public class LightEnemy extends Enemy {

    /**
     * Vytvorí nového ľahkého nepriateľa, ktorý sa pohybuje po zadanej ceste.
     *
     * @param path cesta, po ktorej sa nepriateľ pohybuje
     */
    public LightEnemy(Path path) {
        super(
                EnemyType.LIGHT,
                10,
                path,
                "images/enemy_light.png",
                "images/light_dead.png",
                50,
                60,
                0,
                80,
                74
        );
    }
}
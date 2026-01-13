package sk.uniza.fri.td.entities;

import sk.uniza.fri.td.world.Path;

/**
 * Reprezentuje obrneného nepriateľa.
 * ArmoredEnemy:
 * - má stredné zdravie
 * - disponuje brnením znižujúcim poškodenie
 * - je pomalší než ľahký nepriateľ
 */
public class ArmoredEnemy extends Enemy {

    /**
     * Vytvorí nového obrneného nepriateľa pohybujúceho sa po zadanej ceste.
     *
     * @param path cesta, po ktorej sa nepriateľ pohybuje
     */
    public ArmoredEnemy(Path path) {
        super(
                EnemyType.ARMORED,
                20,
                path,
                "images/enemy_armored.png",
                "images/armored_dead.png",
                120,
                55,
                5,
                80,
                80
        );
    }
}
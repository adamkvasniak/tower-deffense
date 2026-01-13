package sk.uniza.fri.td.systems;

import sk.uniza.fri.td.economy.EconomySystem;
import sk.uniza.fri.td.entities.Tower;
import sk.uniza.fri.td.world.GridMap;
import sk.uniza.fri.td.world.Tile;

/**
 * Zabezpečuje umiestňovanie veží na hernej mape.
 * Systém:
 * - kontroluje pravidlá mapy pre umiestnenie veží
 * - overuje dostupnosť peňazí
 * - vytvára nové veže pri úspešnom umiestnení
 */
public class TowerPlacementSystem {

    private static final int TOWER_COST = 50;

    private final GridMap map;
    private final EconomySystem economy;

    /**
     * Vytvorí systém pre umiestňovanie veží.
     *
     * @param map     herná mapa použitá na validáciu umiestnenia
     * @param economy ekonomický systém hráča
     */
    public TowerPlacementSystem(GridMap map, EconomySystem economy) {
        this.map = map;
        this.economy = economy;
    }

    /**
     * Pokúsi sa umiestniť vežu na zadanú dlaždicu.
     *
     * @param tile dlaždica, na ktorú hráč klikol
     * @return nová veža pri úspechu, inak null
     */
    public Tower placeTower(Tile tile) {

        if (!this.map.canBuildAt(tile.getRow(), tile.getCol())) {
            return null;
        }

        if (!this.economy.canAfford(TOWER_COST)) {
            return null;
        }

        if (!this.economy.spend(TOWER_COST)) {
            return null;
        }

        return new Tower(tile, 120, 10, 1.0);
    }
}
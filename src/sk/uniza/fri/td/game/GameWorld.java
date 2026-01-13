package sk.uniza.fri.td.game;

import sk.uniza.fri.td.audio.SoundEffects;
import sk.uniza.fri.td.economy.EconomySystem;
import sk.uniza.fri.td.entities.Enemy;
import sk.uniza.fri.td.entities.Tower;
import sk.uniza.fri.td.systems.LivesSystem;
import sk.uniza.fri.td.systems.TargetingSystem;
import sk.uniza.fri.td.systems.TowerPlacementSystem;
import sk.uniza.fri.td.world.GridMap;
import sk.uniza.fri.td.world.Tile;

import java.util.ArrayList;

/**
 * Predstavuje herný svet a jeho stav.
 *
 * GameWorld:
 * - spravuje mapu, veže a nepriateľov
 * - sprostredkúva vstup hráča
 * - zabezpečuje čistenie herného sveta
 */
public class GameWorld {

    private final GridMap map;
    private final TowerPlacementSystem towerPlacement;
    private final TargetingSystem targetingSystem;
    private final LivesSystem lives;
    private final ArrayList<Tower> towers;
    private final ArrayList<Enemy> enemies;

    /**
     * Vytvorí herný svet so všetkými potrebnými systémami.
     *
     * @param sounds   zvukové efekty
     * @param economy  ekonomický systém hráča
     * @param lives    systém životov hráča
     */
    public GameWorld(SoundEffects sounds, EconomySystem economy, LivesSystem lives) {
        this.lives = lives;
        this.map = new GridMap(10, 10, 80, 17);

        this.towers = new ArrayList<>();
        this.enemies = new ArrayList<>();

        this.towerPlacement = new TowerPlacementSystem(this.map, economy);
        this.targetingSystem = new TargetingSystem(this.towers, this.enemies, sounds, economy);
    }

    // ===== PRÍSTUPOVÉ METÓDY =====

    /**
     * Vráti zoznam všetkých nepriateľov v hre.
     *
     * @return zoznam nepriateľov
     */
    public ArrayList<Enemy> getEnemies() {
        return this.enemies;
    }

    /**
     * Vráti systém zameriavania.
     *
     * @return targeting systém
     */
    public TargetingSystem getTargetingSystem() {
        return this.targetingSystem;
    }

    /**
     * Vráti hernú mapu.
     *
     * @return herná mapa
     */
    public GridMap getMap() {
        return this.map;
    }

    // ===== VSTUP HRÁČA =====

    /**
     * Spracuje kliknutie myšou na hernú mapu.
     *
     * @param x x-ová súradnica kliknutia
     * @param y y-ová súradnica kliknutia
     * @return true, ak bola veža úspešne umiestnená
     */
    public boolean handleMouseClick(int x, int y) {
        Tile tile = this.map.getTileAtPixel(x, y);
        if (tile == null) {
            return false;
        }

        Tower tower = this.towerPlacement.placeTower(tile);
        if (tower != null) {
            this.towers.add(tower);
            return true;
        }

        return false;
    }

    // ===== ČISTENIE SVETA =====

    /**
     * Odstráni nepriateľov, ktorí sú mimo hry,
     * a spracuje úniky nepriateľov.
     */
    public void cleanup() {
        this.enemies.removeIf(enemy -> {
            if (enemy.hasLeaked()) {
                this.lives.loseLives(1);
            }
            return enemy.isRemovable();
        });
    }
}
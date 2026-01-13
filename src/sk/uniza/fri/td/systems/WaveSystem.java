package sk.uniza.fri.td.systems;

import sk.uniza.fri.td.entities.*;
import sk.uniza.fri.td.world.Path;

import java.util.List;

/**
 * Riadi priebeh vĺn nepriateľov v hre.
 * Zodpovednosti:
 * - postupné spawnovanie nepriateľov
 * - zvyšovanie obtiažnosti medzi vlnami
 * - detekcia ukončenia vlny
 */
public class WaveSystem {

    private final Path path;
    private final List<Enemy> enemies;

    private int currentWave;

    // spawnovanie
    private int enemiesToSpawn;
    private double spawnTimer;
    private double spawnInterval;

    // stav vĺn
    private boolean waveActive;
    private double interWaveDelay;
    private double interWaveTimer;

    /**
     * Vytvorí systém vĺn s danou cestou a zoznamom nepriateľov.
     *
     * @param path    cesta, po ktorej sa budú nepriatelia pohybovať
     * @param enemies zoznam nepriateľov v hre
     */
    public WaveSystem(Path path, List<Enemy> enemies) {
        this.path = path;
        this.enemies = enemies;

        this.currentWave = 0;
        this.waveActive = false;
        this.interWaveDelay = 3.0;
        this.interWaveTimer = 0;

        this.startNextWave();
    }

    // ===== AKTUALIZÁCIA =====

    /**
     * Aktualizuje stav vĺn na základe uplynutého času.
     *
     * @param deltaTime čas od poslednej aktualizácie v sekundách
     */
    public void update(double deltaTime) {

        if (!this.waveActive) {
            this.interWaveTimer -= deltaTime;
            if (this.interWaveTimer <= 0) {
                this.startNextWave();
            }
            return;
        }

        this.spawnTimer -= deltaTime;
        if (this.spawnTimer <= 0 && this.enemiesToSpawn > 0) {
            this.spawnEnemy();
            this.enemiesToSpawn--;
            this.spawnTimer = this.spawnInterval;
        }

        if (this.enemiesToSpawn == 0 && this.noAliveEnemies()) {
            this.waveActive = false;
            this.interWaveTimer = this.interWaveDelay;
        }
    }

    // ===== LOGIKA VĹN =====

    private void startNextWave() {
        this.currentWave++;
        this.waveActive = true;

        this.enemiesToSpawn = 5 + this.currentWave * 2;
        this.spawnInterval = Math.max(0.4, 1.2 - this.currentWave * 0.05);
        this.spawnTimer = 0;
    }

    private void spawnEnemy() {
        Enemy enemy;

        if (this.currentWave % 5 == 0) {
            enemy = new ArmoredEnemy(this.path);
        } else {
            enemy = new LightEnemy(this.path);
        }

        this.enemies.add(enemy);
    }

    private boolean noAliveEnemies() {
        for (Enemy enemy : this.enemies) {
            if (!enemy.isRemovable()) {
                return false;
            }
        }
        return true;
    }

    // ===== GETTERY =====

    /**
     * Vráti číslo aktuálnej vlny.
     *
     * @return aktuálna vlna
     */
    public int getCurrentWave() {
        return this.currentWave;
    }

    /**
     * Zistí, či je vlna práve aktívna.
     *
     * @return true, ak je vlna aktívna
     */
    public boolean isWaveActive() {
        return this.waveActive;
    }
}
package sk.uniza.fri.td.entities;

/**
 * Reprezentuje výsledok aplikovania poškodenia na nepriateľa.
 * Používa sa na:
 * - vyhodnotenie zásahu
 * - spustenie zvukov
 * - udelenie odmien
 */
public enum DamageResult {

    /**
     * Žiadny efekt (napr. cieľ už nie je aktívny).
     */
    NONE,

    /**
     * Nepriateľ bol zasiahnutý, ale prežil.
     */
    HIT,

    /**
     * Nepriateľ bol zabitý.
     */
    KILLED
}
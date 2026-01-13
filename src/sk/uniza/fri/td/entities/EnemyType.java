package sk.uniza.fri.td.entities;

/**
 * Reprezentuje logický typ nepriateľa.
 *
 * Typ nepriateľa sa používa na:
 * - rozlíšenie správania
 * - prehrávanie zvukov
 * - balans hry
 */
public enum EnemyType {

    /**
     * Ľahký nepriateľ s nízkym zdravím.
     */
    LIGHT,

    /**
     * Obrnený nepriateľ so zvýšenou odolnosťou.
     */
    ARMORED,

    /**
     * Boss nepriateľ s vysokým zdravím a odmenou.
     */
    BOSS
}
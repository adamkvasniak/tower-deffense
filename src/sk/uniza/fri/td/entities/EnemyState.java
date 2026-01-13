package sk.uniza.fri.td.entities;

/**
 * Reprezentuje aktuálny stav nepriateľa.
 *
 * Stav určuje, ako sa nepriateľ správa a
 * či je ešte súčasťou hernej simulácie.
 */
public enum EnemyState {

    /**
     * Nepriateľ je aktívny a pohybuje sa.
     */
    ALIVE,

    /**
     * Nepriateľ prehráva animáciu smrti.
     */
    DYING,

    /**
     * Nepriateľ je odstránený z hry.
     */
    REMOVED
}
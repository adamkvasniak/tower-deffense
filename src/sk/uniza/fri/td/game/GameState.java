package sk.uniza.fri.td.game;

/**
 * Reprezentuje hlavné stavy životného cyklu hry.
 * Určuje, v akom režime sa hra momentálne nachádza.
 */
public enum GameState {

    /**
     * Hra aktívne prebieha.
     */
    PLAYING,

    /**
     * Hra skončila (game over).
     */
    GAME_OVER
}
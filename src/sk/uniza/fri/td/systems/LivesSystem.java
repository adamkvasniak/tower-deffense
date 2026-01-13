package sk.uniza.fri.td.systems;

/**
 * Spravuje počet životov hráča (základňu).
 * LivesSystem:
 * - uchováva aktuálny počet životov
 * - umožňuje ich odoberanie podľa herných pravidiel
 * - poskytuje informáciu o stave hry
 */
public class LivesSystem {

    private int lives;

    /**
     * Vytvorí systém životov so zadaným počiatočným počtom.
     *
     * @param startingLives počiatočný počet životov
     */
    public LivesSystem(int startingLives) {
        if (startingLives <= 0) {
            throw new IllegalArgumentException("Starting lives must be > 0");
        }
        this.lives = startingLives;
    }

    // ===== DOTAZY =====

    /**
     * Vráti aktuálny počet životov hráča.
     *
     * @return počet životov
     */
    public int getLives() {
        return this.lives;
    }

    /**
     * Zistí, či hráč prehral hru.
     *
     * @return true, ak počet životov klesol na nulu
     */
    public boolean isGameOver() {
        return this.lives <= 0;
    }

    // ===== ZMENY STAVU =====

    /**
     * Odoberie zadaný počet životov hráčovi.
     *
     * @param amount počet životov na odobratie
     */
    public void loseLives(int amount) {
        if (amount <= 0) {
            return;
        }

        this.lives -= amount;
        if (this.lives < 0) {
            this.lives = 0;
        }
    }
}
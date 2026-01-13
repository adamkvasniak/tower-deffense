package sk.uniza.fri.td.economy;

/**
 * Spravuje ekonomiku hráča.
 * EconomySystem:
 * - uchováva aktuálny stav peňazí
 * - overuje dostupnosť prostriedkov
 * - umožňuje míňanie a získavanie peňazí
 */
public class EconomySystem {

    private int money;

    /**
     * Vytvorí ekonomický systém s počiatočným stavom peňazí.
     *
     * @param startingMoney počiatočné množstvo peňazí
     */
    public EconomySystem(int startingMoney) {
        if (startingMoney < 0) {
            throw new IllegalArgumentException("Starting money cannot be negative");
        }
        this.money = startingMoney;
    }

    // ===== DOTAZY =====

    /**
     * Vráti aktuálny stav peňazí.
     *
     * @return množstvo peňazí
     */
    public int getMoney() {
        return this.money;
    }

    /**
     * Overí, či má hráč dostatok peňazí.
     *
     * @param cost požadovaná suma
     * @return true, ak je suma dostupná
     */
    public boolean canAfford(int cost) {
        if (cost < 0) {
            throw new IllegalArgumentException("Cost cannot be negative");
        }
        return this.money >= cost;
    }

    // ===== ZMENY STAVU =====

    /**
     * Pokúsi sa minúť zadanú sumu peňazí.
     *
     * @param cost suma na minutie
     * @return true, ak sa suma úspešne minula
     */
    public boolean spend(int cost) {
        if (cost < 0) {
            throw new IllegalArgumentException("Cost cannot be negative");
        }

        if (!this.canAfford(cost)) {
            return false;
        }

        this.money -= cost;
        return true;
    }

    /**
     * Pridá zadanú sumu peňazí.
     *
     * @param amount suma, ktorá sa má pridať
     */
    public void earn(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Earn amount cannot be negative");
        }

        this.money += amount;
    }
}
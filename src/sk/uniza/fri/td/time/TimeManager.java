package sk.uniza.fri.td.time;

/**
 * Spravuje herný čas a pevný simulačný krok.
 * TimeManager:
 * - počíta čas medzi snímkami
 * - akumuluje čas pre fixed-step simuláciu
 * - poskytuje delta čas pre hernú logiku
 */
public class TimeManager {

    private final double fixedStep;
    private double accumulator;
    private long lastTime;
    private double frameTime;

    /**
     * Vytvorí správcu času s daným pevným krokom simulácie.
     *
     * @param fixedStep pevný časový krok v sekundách
     */
    public TimeManager(double fixedStep) {
        this.fixedStep = fixedStep;
        this.accumulator = 0;
        this.lastTime = System.nanoTime();
        this.frameTime = 0;
    }

    /**
     * Spustí nový frame a aktualizuje časové hodnoty.
     * Musí byť volané na začiatku každého herného cyklu.
     */
    public void beginFrame() {
        long now = System.nanoTime();
        this.frameTime = (now - this.lastTime) / 1_000_000_000.0;
        this.lastTime = now;

        // bezpečnostný limit proti veľkým skokom času
        if (this.frameTime > 0.25) {
            this.frameTime = 0.25;
        }

        this.accumulator += this.frameTime;
    }

    /**
     * Zistí, či je dostupný ďalší simulačný krok.
     *
     * @return true, ak je možné vykonať ďalší krok simulácie
     */
    public boolean hasNextStep() {
        return this.accumulator >= this.fixedStep;
    }

    /**
     * Vráti veľkosť pevného simulačného kroku.
     *
     * @return pevný krok v sekundách
     */
    public double getStep() {
        return this.fixedStep;
    }

    /**
     * Spotrebuje jeden simulačný krok z akumulovaného času.
     */
    public void consumeStep() {
        this.accumulator -= this.fixedStep;
    }

    /**
     * Vráti čas posledného frame v sekundách.
     *
     * @return čas frame
     */
    public double getFrameTime() {
        return this.frameTime;
    }
}
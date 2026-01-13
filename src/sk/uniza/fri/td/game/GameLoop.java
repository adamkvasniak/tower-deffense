package sk.uniza.fri.td.game;

import fri.shapesge.engine.Game;
import sk.uniza.fri.td.audio.AudioManager;
import sk.uniza.fri.td.economy.EconomySystem;
import sk.uniza.fri.td.displays.MoneyDisplay;
import sk.uniza.fri.td.entities.Enemy;
import sk.uniza.fri.td.systems.LivesSystem;
import sk.uniza.fri.td.systems.WaveSystem;
import sk.uniza.fri.td.time.TimeManager;
import sk.uniza.fri.td.displays.LivesDisplay;
import sk.uniza.fri.td.displays.WaveDisplay;

/**
 * Hlavná herná slučka aplikácie.
 *
 * GameLoop:
 * - riadi herný cyklus a časovanie
 * - koordinuje herné systémy
 * - spracúva vstup hráča
 * - zabezpečuje prechody medzi stavmi hry
 */
public class GameLoop {

    private static final double FIXED_STEP = 1.0 / 60.0;
    private static final double GAME_OVER_DELAY = 7.0;

    private GameState state;
    private double gameOverTimer;

    private final WaveSystem waves;
    private final GameWorld world;
    private final TimeManager time;
    private final AudioManager audio;
    private final EconomySystem economy;
    private final MoneyDisplay moneyDisplay;
    private final WaveDisplay waveDisplay;
    private final LivesSystem lives;
    private final LivesDisplay livesDisplay;

    /**
     * Vytvorí a inicializuje hlavnú hernú slučku.
     */
    public GameLoop() {
        this.state = GameState.PLAYING;
        this.gameOverTimer = 0;

        this.time = new TimeManager(FIXED_STEP);
        this.audio = new AudioManager();

        this.lives = new LivesSystem(3);
        this.livesDisplay = new LivesDisplay(this.lives);

        this.economy = new EconomySystem(200);
        this.moneyDisplay = new MoneyDisplay(this.economy);

        this.world = new GameWorld(this.audio.getSounds(), this.economy, this.lives);
        this.waves = new WaveSystem(this.world.getMap().getPath(), this.world.getEnemies());
        this.waveDisplay = new WaveDisplay(this.waves);

        this.audio.onGameStarted();
        Game.getGame().registerEventTarget(this);
    }

    // ===== ENGINE CALLBACK =====

    /**
     * Aktualizuje hernú logiku počas jedného ticku enginu.
     */
    public void onTick() {

        this.time.beginFrame();

        if (this.state == GameState.PLAYING) {

            while (this.time.hasNextStep()) {

                this.waves.update(this.time.getStep());

                for (Enemy enemy : this.world.getEnemies()) {
                    enemy.update(this.time.getStep());
                }

                this.world.getTargetingSystem().update(this.time.getStep());
                this.world.cleanup();

                this.time.consumeStep();
            }

            if (this.lives.isGameOver()) {
                this.state = GameState.GAME_OVER;
                this.gameOverTimer = 0;
                this.audio.onGameOver();
            }
        }

        if (this.state == GameState.GAME_OVER) {
            this.gameOverTimer += this.time.getFrameTime();

            if (this.gameOverTimer >= GAME_OVER_DELAY) {
                System.exit(0);
            }
        }

        this.audio.update();
        this.moneyDisplay.update();
        this.waveDisplay.update();
        this.livesDisplay.update();
    }

    /**
     * Alias metóda pre engine.
     */
    public void tick() {
        this.onTick();
    }

    /**
     * Alias metóda pre engine.
     */
    public void onUpdate() {
        this.onTick();
    }

    // ===== VSTUP HRÁČA =====

    /**
     * Spracuje kliknutie myšou počas hry.
     *
     * @param x x-ová súradnica kliknutia
     * @param y y-ová súradnica kliknutia
     */
    public void onMouseClick(int x, int y) {
        if (this.state != GameState.PLAYING) {
            return;
        }

        if (this.world.handleMouseClick(x, y)) {
            this.audio.getSounds().playTowerPlaced();
        } else {
            this.audio.getSounds().playError();
        }
    }
}
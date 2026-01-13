package sk.uniza.fri.td.world;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Reprezentuje hernú mapu vo forme mriežky dlaždíc.
 * GridMap:
 * - generuje náhodnú mapu podľa obtiažnosti
 * - vytvára cestu pre nepriateľov
 * - poskytuje API na prácu s dlaždicami
 */
public class GridMap {

    private final int rows;
    private final int cols;
    private final int tileSize;
    private Path path;
    private final Tile[][] tiles;

    /**
     * Vytvorí novú hernú mapu so zadanými rozmermi a obtiažnosťou.
     *
     * @param rows           počet riadkov mapy
     * @param cols           počet stĺpcov mapy
     * @param tileSize       veľkosť jednej dlaždice v pixeloch
     * @param mapDifficulty  obtiažnosť mapy (ovplyvňuje tvar cesty)
     */
    public GridMap(int rows, int cols, int tileSize, int mapDifficulty) {
        this.rows = rows;
        this.cols = cols;
        this.tileSize = tileSize;
        this.tiles = new Tile[this.rows][this.cols];

        this.createMap(mapDifficulty);
    }

    // ===== GENEROVANIE MAPY =====

    private void createMap(int mapDifficulty) {

        Random random = new Random();
        int minSegmentHeight = Math.min(this.rows - 2, 2 + mapDifficulty);
        int maxSegmentHeight = Math.min(this.rows - 2, 4 + mapDifficulty);

        double blockedChance = Math.min(0.10 + mapDifficulty * 0.05, 0.45);

        // vyplnenie mapy trávou
        for (int r = 0; r < this.rows; r++) {
            for (int c = 0; c < this.cols; c++) {
                this.tiles[r][c] = new Tile(r, c, this.tileSize, TileType.GRASS);
            }
        }

        // generovanie cesty
        List<Path.Point> pathPoints = new ArrayList<>();

        boolean leftToRight = random.nextBoolean();
        int currentRow = this.rows - 1;

        int startCol = leftToRight ? 0 : this.cols - 1;
        this.setPathTile(currentRow, startCol, pathPoints);

        while (currentRow > 0) {

            int row = currentRow;
            int fromCol = leftToRight ? 0 : this.cols - 1;
            int toCol = leftToRight ? this.cols - 1 : 0;
            int step = fromCol < toCol ? 1 : -1;

            for (int c = fromCol; c != toCol + step; c += step) {
                this.setPathTile(row, c, pathPoints);
            }

            int segmentHeight = random.nextInt(maxSegmentHeight - minSegmentHeight + 1) + minSegmentHeight;
            int verticalCol = toCol;

            for (int i = 1; i <= segmentHeight && currentRow - i >= 0; i++) {
                this.setPathTile(currentRow - i, verticalCol, pathPoints);
            }

            currentRow -= segmentHeight;
            leftToRight = !leftToRight;
        }

        // blokované dlaždice mimo cesty
        for (int r = 0; r < this.rows; r++) {
            for (int c = 0; c < this.cols; c++) {
                if (this.tiles[r][c].getType() == TileType.GRASS && random.nextDouble() < blockedChance) {
                    this.tiles[r][c] = new Tile(r, c, this.tileSize, TileType.BLOCKED);
                }
            }
        }

        this.path = new Path(new ArrayList<>(pathPoints));
    }

    private void setPathTile(int row, int col, List<Path.Point> pathPoints) {

        if (this.tiles[row][col].getType() != TileType.PATH) {
            this.tiles[row][col] = new Tile(row, col, this.tileSize, TileType.PATH);
        }

        Path.Point point = this.tileCenter(row, col);

        if (pathPoints.isEmpty()) {
            pathPoints.add(point);
            return;
        }

        Path.Point last = pathPoints.get(pathPoints.size() - 1);
        if (last.getX() != point.getX() || last.getY() != point.getY()) {
            pathPoints.add(point);
        }
    }

    private Path.Point tileCenter(int row, int col) {
        int x = col * this.tileSize + this.tileSize / 2;
        int y = row * this.tileSize + this.tileSize / 2;
        return new Path.Point(x, y);
    }

    // ===== LOGIKA MAPY =====

    /**
     * Zistí, či je možné postaviť vežu na danej pozícii.
     *
     * @param row riadok dlaždice
     * @param col stĺpec dlaždice
     * @return true, ak je možné stavať
     */
    public boolean canBuildAt(int row, int col) {
        if (!this.isInside(row, col)) {
            return false;
        }

        Tile tile = this.tiles[row][col];
        return tile.getType() == TileType.GRASS && !tile.hasTower();
    }

    // ===== KONVERZIE =====

    /**
     * Vráti dlaždicu na základe pixelovej pozície.
     *
     * @param x x-ová súradnica v pixeloch
     * @param y y-ová súradnica v pixeloch
     * @return dlaždica alebo null, ak je mimo mapy
     */
    public Tile getTileAtPixel(int x, int y) {
        int col = x / this.tileSize;
        int row = y / this.tileSize;

        if (!this.isInside(row, col)) {
            return null;
        }

        return this.tiles[row][col];
    }

    private boolean isInside(int row, int col) {
        return row >= 0 && row < this.rows && col >= 0 && col < this.cols;
    }

    // ===== GETTERY =====

    /**
     * Vráti cestu, po ktorej sa pohybujú nepriatelia.
     *
     * @return cesta nepriateľov
     */
    public Path getPath() {
        return this.path;
    }
}
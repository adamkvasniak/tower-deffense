package sk.uniza.fri.td.world;

import java.util.ArrayList;

/**
 * Reprezentuje cestu, po ktorej sa pohybujú nepriatelia.
 *
 * Cesta je definovaná ako sekvencia bodov v priestore
 * a je určená len na sekvenčné čítanie.
 */
public class Path {

    private final ArrayList<Point> points;

    /**
     * Vytvorí novú cestu zo zoznamu bodov.
     * Vstupný zoznam je skopírovaný, aby si Path vlastnila vlastné dáta.
     *
     * @param points zoznam bodov tvoriacich cestu
     */
    public Path(ArrayList<Point> points) {
        this.points = new ArrayList<>(points);
    }

    /**
     * Vráti bod na zadanom indexe cesty.
     *
     * @param index index bodu
     * @return bod cesty
     */
    public Point get(int index) {
        return this.points.get(index);
    }

    /**
     * Vráti počet bodov tvoriacich cestu.
     *
     * @return dĺžka cesty
     */
    public int length() {
        return this.points.size();
    }

    /**
     * Reprezentuje jeden bod cesty v 2D priestore.
     */
    public static class Point {

        private final int x;
        private final int y;

        /**
         * Vytvorí bod cesty so zadanými súradnicami.
         *
         * @param x x-ová súradnica
         * @param y y-ová súradnica
         */
        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        /**
         * Vráti x-ovú súradnicu bodu.
         *
         * @return x-ová súradnica
         */
        public int getX() {
            return this.x;
        }

        /**
         * Vráti y-ovú súradnicu bodu.
         *
         * @return y-ová súradnica
         */
        public int getY() {
            return this.y;
        }
    }
}
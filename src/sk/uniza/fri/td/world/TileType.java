package sk.uniza.fri.td.world;

import java.util.Random;

public enum TileType {

    GRASS(new String[] {
            "images/1.png",
    }),

    PATH(new String[] {
            "images/7.png",
            //"images/8.png"
    }),

    BLOCKED(new String[] {
            "images/2.png",
            "images/3.png",
            "images/4.png",
            "images/9.png",
            "images/10.png",
            "images/blocked_1.png",
            "images/blocked_2.png"
    });

    private static final Random RANDOM = new Random();

    private final String[] imagePaths;

    TileType(String[] imagePaths) {
        this.imagePaths = imagePaths;
    }

    public String getRandomImagePath() {
        return imagePaths[RANDOM.nextInt(imagePaths.length)];
    }
}
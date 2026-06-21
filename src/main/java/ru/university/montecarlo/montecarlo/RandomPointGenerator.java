package ru.university.montecarlo.montecarlo;

import ru.university.montecarlo.geometry.BoundingBox;
import ru.university.montecarlo.geometry.Point;

import java.util.Random;

public class RandomPointGenerator {

    private final Random random;

    public RandomPointGenerator() {
        this.random = new Random();
    }

    public RandomPointGenerator(long seed) {
        this.random = new Random(seed);
    }

    public Point nextPoint(BoundingBox boundingBox) {
        if (boundingBox == null) {
            throw new IllegalArgumentException("Bounding box must not be null");
        }

        double x = boundingBox.getMinX()
                + random.nextDouble() * boundingBox.getWidth();

        double y = boundingBox.getMinY()
                + random.nextDouble() * boundingBox.getHeight();

        return new Point(x, y);
    }
}
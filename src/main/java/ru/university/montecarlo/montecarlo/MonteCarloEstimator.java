package ru.university.montecarlo.montecarlo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.university.montecarlo.geometry.BoundingBox;
import ru.university.montecarlo.geometry.Point;
import ru.university.montecarlo.geometry.Shape;

public class MonteCarloEstimator {

    private static final Logger logger = LoggerFactory.getLogger(MonteCarloEstimator.class);

    private final Shape shape;
    private final RandomPointGenerator pointGenerator;

    public MonteCarloEstimator(Shape shape, RandomPointGenerator pointGenerator) {
        if (shape == null) {
            throw new IllegalArgumentException("Shape must not be null");
        }
        if (pointGenerator == null) {
            throw new IllegalArgumentException("Point generator must not be null");
        }

        this.shape = shape;
        this.pointGenerator = pointGenerator;
    }

    public EstimationResult estimate(long sampleCount) {
        if (sampleCount <= 0) {
            throw new IllegalArgumentException("Sample count must be greater than zero");
        }

        BoundingBox boundingBox = shape.getBoundingBox();
        double boundingArea = boundingBox.getArea();

        long insideCount = 0L;
        long outsideCount = 0L;

        long startTime = System.nanoTime();

        for (long i = 0; i < sampleCount; i++) {
            Point point = pointGenerator.nextPoint(boundingBox);

            if (shape.contains(point)) {
                insideCount++;
            } else {
                outsideCount++;
            }
        }

        long endTime = System.nanoTime();
        double estimatedArea = boundingArea * insideCount / (double) sampleCount;
        double exactArea = shape.getExactArea();
        double absoluteError = Math.abs(exactArea - estimatedArea);
        double relativeError = exactArea == 0.0 ? 0.0 : absoluteError / exactArea;
        double elapsedMilliseconds = (endTime - startTime) / 1_000_000.0;

        EstimationResult result = new EstimationResult(
                sampleCount,
                insideCount,
                outsideCount,
                estimatedArea,
                exactArea,
                absoluteError,
                relativeError,
                elapsedMilliseconds
        );

        logger.info(
                "Monte Carlo estimation completed: samples={}, inside={}, outside={}, estimatedArea={}, exactArea={}, relativeError={}, timeMs={}",
                sampleCount,
                insideCount,
                outsideCount,
                estimatedArea,
                exactArea,
                relativeError,
                elapsedMilliseconds
        );

        return result;
    }
}
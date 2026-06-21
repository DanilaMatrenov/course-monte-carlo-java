package ru.university.montecarlo.montecarlo;

import org.junit.jupiter.api.Test;
import ru.university.montecarlo.geometry.DefShape;
import ru.university.montecarlo.geometry.Shape;

import static org.junit.jupiter.api.Assertions.*;

class MonteCarloEstimatorTest {

    @Test
    void shouldEstimateAreaWithAcceptableAccuracy() {
        Shape shape = new DefShape();
        RandomPointGenerator generator = new RandomPointGenerator(42L);
        MonteCarloEstimator estimator =
                new MonteCarloEstimator(shape, generator);

        EstimationResult result = estimator.estimate(1_000_000);

        double relativeError = result.getRelativeError();

        assertTrue(relativeError < 0.02,
                "Relative error should be less than 2%");
    }

    @Test
    void shouldReturnPositiveElapsedTime() {
        Shape shape = new DefShape();
        RandomPointGenerator generator = new RandomPointGenerator(42L);
        MonteCarloEstimator estimator =
                new MonteCarloEstimator(shape, generator);

        EstimationResult result = estimator.estimate(10_000);

        assertTrue(result.getElapsedMilliseconds() > 0.0);
    }

    @Test
    void shouldThrowExceptionForInvalidSampleCount() {
        Shape shape = new DefShape();
        RandomPointGenerator generator = new RandomPointGenerator(42L);
        MonteCarloEstimator estimator =
                new MonteCarloEstimator(shape, generator);

        assertThrows(
                IllegalArgumentException.class,
                () -> estimator.estimate(0)
        );
    }

    @Test
    void shouldPreserveSampleCount() {
        Shape shape = new DefShape();
        RandomPointGenerator generator = new RandomPointGenerator(42L);
        MonteCarloEstimator estimator =
                new MonteCarloEstimator(shape, generator);

        long sampleCount = 50_000;
        EstimationResult result =
                estimator.estimate(sampleCount);

        assertEquals(sampleCount, result.getSampleCount());
        assertEquals(
                sampleCount,
                result.getInsideCount() + result.getOutsideCount()
        );
    }
}
package ru.university.montecarlo.experiment;

import org.junit.jupiter.api.Test;
import ru.university.montecarlo.geometry.DefShape;
import ru.university.montecarlo.geometry.Shape;
import ru.university.montecarlo.montecarlo.MonteCarloEstimator;
import ru.university.montecarlo.montecarlo.RandomPointGenerator;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ExperimentRunnerTest {

    @Test
    void shouldRunAllExperiments() {
        Shape shape = new DefShape();
        RandomPointGenerator generator = new RandomPointGenerator(42L);
        MonteCarloEstimator estimator =
                new MonteCarloEstimator(shape, generator);

        ExperimentRunner runner =
                new ExperimentRunner(estimator);

        List<Integer> sampleSizes =
                Arrays.asList(1000, 10000, 100000);

        List<ExperimentResult> results =
                runner.runExperiments(sampleSizes);

        assertEquals(3, results.size());
    }

    @Test
    void shouldPreserveSampleSizesOrder() {
        Shape shape = new DefShape();
        RandomPointGenerator generator = new RandomPointGenerator(42L);
        MonteCarloEstimator estimator =
                new MonteCarloEstimator(shape, generator);

        ExperimentRunner runner =
                new ExperimentRunner(estimator);

        List<Integer> sampleSizes =
                Arrays.asList(1000, 10000, 100000);

        List<ExperimentResult> results =
                runner.runExperiments(sampleSizes);

        assertEquals(1000L, results.get(0).getSampleCount());
        assertEquals(10000L, results.get(1).getSampleCount());
        assertEquals(100000L, results.get(2).getSampleCount());
    }

    @Test
    void shouldThrowExceptionForEmptyList() {
        Shape shape = new DefShape();
        RandomPointGenerator generator = new RandomPointGenerator(42L);
        MonteCarloEstimator estimator =
                new MonteCarloEstimator(shape, generator);

        ExperimentRunner runner =
                new ExperimentRunner(estimator);

        assertThrows(
                IllegalArgumentException.class,
                () -> runner.runExperiments(Arrays.asList())
        );
    }

    @Test
    void shouldReturnPositiveExecutionTimeForEachExperiment() {
        Shape shape = new DefShape();
        RandomPointGenerator generator = new RandomPointGenerator(42L);
        MonteCarloEstimator estimator =
                new MonteCarloEstimator(shape, generator);

        ExperimentRunner runner =
                new ExperimentRunner(estimator);

        List<ExperimentResult> results =
                runner.runExperiments(Arrays.asList(1000, 10000));

        for (ExperimentResult result : results) {
            assertTrue(result.getElapsedMilliseconds() > 0.0);
        }
    }
}
package ru.university.montecarlo.experiment;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.university.montecarlo.montecarlo.EstimationResult;
import ru.university.montecarlo.montecarlo.MonteCarloEstimator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PerformanceProfiler {

    private static final Logger logger = LoggerFactory.getLogger(PerformanceProfiler.class);

    private final MonteCarloEstimator estimator;

    public PerformanceProfiler(MonteCarloEstimator estimator) {
        if (estimator == null) {
            throw new IllegalArgumentException("Estimator must not be null");
        }
        this.estimator = estimator;
    }

    public ProfileSummary profile(long sampleCount, int warmupRuns, int measuredRuns) {
        if (sampleCount <= 0) {
            throw new IllegalArgumentException("Sample count must be greater than zero");
        }
        if (warmupRuns < 0) {
            throw new IllegalArgumentException("Warmup runs must not be negative");
        }
        if (measuredRuns <= 0) {
            throw new IllegalArgumentException("Measured runs must be greater than zero");
        }

        logger.info(
                "Starting profiling: sampleCount={}, warmupRuns={}, measuredRuns={}",
                sampleCount,
                warmupRuns,
                measuredRuns
        );

        for (int i = 0; i < warmupRuns; i++) {
            EstimationResult warmupResult = estimator.estimate(sampleCount);
            logger.debug(
                    "Warmup run {} completed: timeMs={}",
                    i + 1,
                    warmupResult.getElapsedMilliseconds()
            );
        }

        List<Double> times = new ArrayList<>();
        List<Double> relativeErrors = new ArrayList<>();

        for (int i = 0; i < measuredRuns; i++) {
            EstimationResult result = estimator.estimate(sampleCount);
            times.add(result.getElapsedMilliseconds());
            relativeErrors.add(result.getRelativeError());

            logger.info(
                    "Measured run {} completed: timeMs={}, relativeError={}",
                    i + 1,
                    result.getElapsedMilliseconds(),
                    result.getRelativeError()
            );
        }

        ProfileSummary summary = new ProfileSummary(
                sampleCount,
                warmupRuns,
                measuredRuns,
                times,
                relativeErrors
        );

        logger.info("Profiling completed: {}", summary);

        return summary;
    }

    public static class ProfileSummary {

        private final long sampleCount;
        private final int warmupRuns;
        private final int measuredRuns;
        private final List<Double> executionTimesMs;
        private final List<Double> relativeErrors;

        public ProfileSummary(long sampleCount,
                              int warmupRuns,
                              int measuredRuns,
                              List<Double> executionTimesMs,
                              List<Double> relativeErrors) {
            this.sampleCount = sampleCount;
            this.warmupRuns = warmupRuns;
            this.measuredRuns = measuredRuns;
            this.executionTimesMs = Collections.unmodifiableList(new ArrayList<>(executionTimesMs));
            this.relativeErrors = Collections.unmodifiableList(new ArrayList<>(relativeErrors));
        }

        public long getSampleCount() {
            return sampleCount;
        }

        public int getWarmupRuns() {
            return warmupRuns;
        }

        public int getMeasuredRuns() {
            return measuredRuns;
        }

        public List<Double> getExecutionTimesMs() {
            return executionTimesMs;
        }

        public List<Double> getRelativeErrors() {
            return relativeErrors;
        }

        public double getMinTimeMs() {
            return executionTimesMs.stream()
                    .mapToDouble(Double::doubleValue)
                    .min()
                    .orElse(0.0);
        }

        public double getMaxTimeMs() {
            return executionTimesMs.stream()
                    .mapToDouble(Double::doubleValue)
                    .max()
                    .orElse(0.0);
        }

        public double getAverageTimeMs() {
            return executionTimesMs.stream()
                    .mapToDouble(Double::doubleValue)
                    .average()
                    .orElse(0.0);
        }

        public double getAverageRelativeError() {
            return relativeErrors.stream()
                    .mapToDouble(Double::doubleValue)
                    .average()
                    .orElse(0.0);
        }

        @Override
        public String toString() {
            return "ProfileSummary{" +
                    "sampleCount=" + sampleCount +
                    ", warmupRuns=" + warmupRuns +
                    ", measuredRuns=" + measuredRuns +
                    ", minTimeMs=" + getMinTimeMs() +
                    ", maxTimeMs=" + getMaxTimeMs() +
                    ", averageTimeMs=" + getAverageTimeMs() +
                    ", averageRelativeError=" + getAverageRelativeError() +
                    '}';
        }
    }
}
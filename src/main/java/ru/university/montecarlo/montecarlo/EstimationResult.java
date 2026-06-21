package ru.university.montecarlo.montecarlo;

public class EstimationResult {

    private final long sampleCount;
    private final long insideCount;
    private final long outsideCount;

    private final double estimatedArea;
    private final double exactArea;

    private final double absoluteError;
    private final double relativeError;

    private final double elapsedMilliseconds;

    public EstimationResult(long sampleCount,
                            long insideCount,
                            long outsideCount,
                            double estimatedArea,
                            double exactArea,
                            double absoluteError,
                            double relativeError,
                            double elapsedMilliseconds) {
        this.sampleCount = sampleCount;
        this.insideCount = insideCount;
        this.outsideCount = outsideCount;
        this.estimatedArea = estimatedArea;
        this.exactArea = exactArea;
        this.absoluteError = absoluteError;
        this.relativeError = relativeError;
        this.elapsedMilliseconds = elapsedMilliseconds;
    }

    public long getSampleCount() {
        return sampleCount;
    }

    public long getInsideCount() {
        return insideCount;
    }

    public long getOutsideCount() {
        return outsideCount;
    }

    public double getEstimatedArea() {
        return estimatedArea;
    }

    public double getExactArea() {
        return exactArea;
    }

    public double getAbsoluteError() {
        return absoluteError;
    }

    public double getRelativeError() {
        return relativeError;
    }

    public double getElapsedMilliseconds() {
        return elapsedMilliseconds;
    }

    public double getAccuracyPercent() {
        return (1.0 - relativeError) * 100.0;
    }

    @Override
    public String toString() {
        return "EstimationResult{" +
                "sampleCount=" + sampleCount +
                ", insideCount=" + insideCount +
                ", outsideCount=" + outsideCount +
                ", estimatedArea=" + estimatedArea +
                ", exactArea=" + exactArea +
                ", absoluteError=" + absoluteError +
                ", relativeError=" + relativeError +
                ", elapsedMilliseconds=" + elapsedMilliseconds +
                '}';
    }
}
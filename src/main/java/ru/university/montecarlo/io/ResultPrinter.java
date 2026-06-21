package ru.university.montecarlo.io;

import ru.university.montecarlo.experiment.ExperimentResult;

import java.util.List;

public class ResultPrinter {

    public void print(List<ExperimentResult> results) {
        if (results == null || results.isEmpty()) {
            System.out.println("No experiment results to display.");
            return;
        }

        printHeader();

        for (ExperimentResult result : results) {
            printRow(result);
        }
    }

    private void printHeader() {
        System.out.printf(
                "%-12s %-16s %-16s %-16s %-16s %-14s %-12s%n",
                "N",
                "EstimatedArea",
                "ExactArea",
                "AbsError",
                "RelError",
                "Accuracy(%)",
                "Time(ms)"
        );

        System.out.println(
                "-----------------------------------------------------------------------------------------------"
        );
    }

    private void printRow(ExperimentResult result) {
        System.out.printf(
                "%-12d %-16.6f %-16.6f %-16.6f %-16.6f %-14.2f %-12.2f%n",
                result.getSampleCount(),
                result.getEstimatedArea(),
                result.getExactArea(),
                result.getAbsoluteError(),
                result.getRelativeError(),
                result.getAccuracyPercent(),
                result.getElapsedMilliseconds()
        );
    }

    public void printSingle(ExperimentResult result) {
        if (result == null) {
            System.out.println("Result is null.");
            return;
        }

        printHeader();
        printRow(result);
    }
}
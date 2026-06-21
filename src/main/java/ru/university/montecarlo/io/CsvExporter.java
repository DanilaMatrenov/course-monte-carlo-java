package ru.university.montecarlo.io;

import ru.university.montecarlo.experiment.ExperimentResult;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Locale;

public class CsvExporter {

    public void export(List<ExperimentResult> results, String filePath) throws IOException {
        if (results == null) {
            throw new IllegalArgumentException("Results list must not be null");
        }
        if (filePath == null || filePath.trim().isEmpty()) {
            throw new IllegalArgumentException("File path must not be null or empty");
        }

        Path path = Paths.get(filePath);
        Path parent = path.getParent();

        if (parent != null) {
            Files.createDirectories(parent);
        }

        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            writer.write("N,EstimatedArea,ExactArea,AbsoluteError,RelativeError,AccuracyPercent,ElapsedMilliseconds");
            writer.newLine();

            for (ExperimentResult result : results) {
                writer.write(toCsvRow(result));
                writer.newLine();
            }
        }
    }

    private String toCsvRow(ExperimentResult result) {
        return String.format(
                Locale.US,
                "%d,%.6f,%.6f,%.6f,%.6f,%.2f,%.2f",
                result.getSampleCount(),
                result.getEstimatedArea(),
                result.getExactArea(),
                result.getAbsoluteError(),
                result.getRelativeError(),
                result.getAccuracyPercent(),
                result.getElapsedMilliseconds()
        );
    }
}
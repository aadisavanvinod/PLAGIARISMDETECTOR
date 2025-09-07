package plagiarism.model;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Config {

    // 🔹 Minimum similarity threshold (0.0 – 1.0) to flag plagiarism
    private static double similarityThreshold = 0.5; // 50%

    // 🔹 Default stopwords list (you can expand this later)
    private static final Set<String> stopwords = new HashSet<>(Arrays.asList(
        "a", "an", "the", "and", "or", "but", "is", "are", "was", "were",
        "in", "on", "at", "of", "to", "for", "with", "by", "as", "from"
    ));

    // 🔹 Report output format: "console", "csv", "pdf"
    private static String reportFormat = "console";

    // =======================
    // Getters & Setters
    // =======================
    public static double getSimilarityThreshold() {
        return similarityThreshold;
    }

    public static void setSimilarityThreshold(double threshold) {
        similarityThreshold = threshold;
    }

    public static Set<String> getStopwords() {
        return stopwords;
    }

    public static String getReportFormat() {
        return reportFormat;
    }

    public static void setReportFormat(String format) {
        if (format.equalsIgnoreCase("console") ||
            format.equalsIgnoreCase("csv") ||
            format.equalsIgnoreCase("pdf")) {
            reportFormat = format.toLowerCase();
        } else {
            throw new IllegalArgumentException("Unsupported report format: " + format);
        }
    }
}

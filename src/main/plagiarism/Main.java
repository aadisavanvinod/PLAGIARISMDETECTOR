package plagiarism;

import plagiarism.model.Document;
import plagiarism.model.SimilarityResult;
import plagiarism.preprocessing.DocumentBatchLoader;
import plagiarism.similarity.SimilarityEngine;
import plagiarism.reporting.ConsoleReporter;
import plagiarism.reporting.CSVReporter;

import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.out.println("Usage: java -jar app.jar <input_folder> [csv_output_path]");
            return;
        }
        String inputFolder = args[0];
        String csvOut = (args.length >= 2) ? args[1] : "output_reports/results.csv";

        // 1) Load + preprocess
        List<Document> docs = DocumentBatchLoader.loadFolder(inputFolder);
        if (docs.size() < 2) {
            System.out.println("Need at least 2 documents in: " + inputFolder);
            return;
        }

        // 2) Compare
        SimilarityEngine engine = new SimilarityEngine();
        List<SimilarityResult> results = engine.compareAll(docs);

        // 3) Report
        ConsoleReporter.print(results);
        CSVReporter.write(results, csvOut);
        System.out.println("\nCSV written to: " + csvOut);
    }
}

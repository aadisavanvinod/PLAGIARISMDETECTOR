package plagiarism.reporting;

import java.nio.file.Path;
import java.util.List;
import plagiarism.model.SimilarityResult;

public class ConsoleReporter {
    public static void print(List<SimilarityResult> results) {
        System.out.printf("%-20s %-20s %-8s %-8s %-10s %-8s%n",
                "Doc1", "Doc2", "Cosine", "KMP", "RabinKarp", "Overall");

        for (SimilarityResult r : results) {
            String doc1Name = Path.of(r.doc1.getFilePath()).getFileName().toString();
            String doc2Name = Path.of(r.doc2.getFilePath()).getFileName().toString();

            System.out.printf("%-20s %-20s %-8.3f %-8.3f %-10.3f %-8.3f%n",
                    doc1Name, doc2Name, r.cosine, r.kmp, r.rabinKarp, r.overall);
        }
    }
}

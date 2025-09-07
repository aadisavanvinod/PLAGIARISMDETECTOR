package plagiarism.reporting;

import java.io.*;
import java.nio.file.*;
import java.util.List;
import plagiarism.model.SimilarityResult;

public class CSVReporter {
    public static void write(List<SimilarityResult> results, String outPath) throws IOException {
        Files.createDirectories(Path.of(outPath).getParent());
        try (BufferedWriter bw = Files.newBufferedWriter(Path.of(outPath))) {
            bw.write("doc1,doc2,cosine,kmp,rabinkarp,overall\n");
            for (SimilarityResult r : results) {
                String doc1Name = Path.of(r.doc1.getFilePath()).getFileName().toString();
                String doc2Name = Path.of(r.doc2.getFilePath()).getFileName().toString();

                bw.write(String.format("%s,%s,%.6f,%.6f,%.6f,%.6f%n",
                        doc1Name, doc2Name, r.cosine, r.kmp, r.rabinKarp, r.overall));
            }
        }
    }
}

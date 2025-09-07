package plagiarism.similarity;

import java.util.*;
import plagiarism.model.Document;
import plagiarism.model.SimilarityResult;

public class SimilarityEngine {

    // Weights (tune later if needed)
    private final double wCos = 1.0, wKmp = 0.0, wRk = 0.0;

    public List<SimilarityResult> compareAll(List<Document> docs) {
        List<SimilarityResult> out = new ArrayList<>();
        for (int i = 0; i < docs.size(); i++) {
            for (int j = i + 1; j < docs.size(); j++) {
                Document a = docs.get(i), b = docs.get(j);

                double c = CosineSimilarity.compute(a, b);
                double k = ExactMatchers.kmpScore(a.getCleanedText(), b.getCleanedText());
                double r = ExactMatchers.rabinKarpScore(a.getCleanedText(), b.getCleanedText());

                double denom = (wCos + wKmp + wRk);
                if (denom == 0) denom = 1;
                double overall = (wCos*c + wKmp*k + wRk*r) / denom;

                out.add(new SimilarityResult(a, b, c, k, r, overall));
            }
        }
        return out;
    }
}

package plagiarism.similarity;

import java.util.*;
import plagiarism.model.Document;

public class CosineSimilarity {

    public static double compute(Document a, Document b) {
        // bag-of-words cosine (lightweight)
        Map<String,Integer> fa = freq(a.getTokens());
        Map<String,Integer> fb = freq(b.getTokens());

        // dot
        double dot = 0.0;
        for (String term : fa.keySet()) {
            Integer vb = fb.get(term);
            if (vb != null) dot += fa.get(term) * vb;
        }
        // norms
        double na = norm(fa.values());
        double nb = norm(fb.values());
        if (na == 0 || nb == 0) return 0.0;
        return dot / (na * nb);
    }

    private static Map<String,Integer> freq(List<String> toks) {
        Map<String,Integer> m = new HashMap<>();
        for (String t : toks) m.merge(t, 1, Integer::sum);
        return m;
    }

    private static double norm(Collection<Integer> vals) {
        long sumSq = 0;
        for (int v : vals) sumSq += (long)v * v;
        return Math.sqrt(sumSq);
    }
}

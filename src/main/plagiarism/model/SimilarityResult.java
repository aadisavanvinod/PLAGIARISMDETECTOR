package plagiarism.model;

public class SimilarityResult {
    public final Document doc1, doc2;
    public final double cosine, kmp, rabinKarp, overall;

    public SimilarityResult(Document doc1, Document doc2,
                            double cosine, double kmp, double rabinKarp, double overall) {
        this.doc1 = doc1;
        this.doc2 = doc2;
        this.cosine = cosine;
        this.kmp = kmp;
        this.rabinKarp = rabinKarp;
        this.overall = overall;
    }
}

package plagiarism.model;

import java.io.File;
import java.util.List;

public class Document {
    private final String docId;
    private final String filePath;
    private String rawText;
    private String cleanedText;
    private List<String> tokens;

    public Document(String docId, String filePath) {
        this.docId = docId;
        this.filePath = filePath;
    }

    public String getDocId() { return docId; }
    public String getFilePath() { return filePath; }
    public String getRawText() { return rawText; }
    public String getCleanedText() { return cleanedText; }
    public List<String> getTokens() { return tokens; }

    public void setRawText(String rawText) { this.rawText = rawText; }
    public void setCleanedText(String cleanedText) { this.cleanedText = cleanedText; }
    public void setTokens(List<String> tokens) { this.tokens = tokens; }

    // 👇 New method to return just the filename (e.g., doc1.pdf instead of path/UUID)
    public String getFileName() {
        return new File(filePath).getName();
    }
}

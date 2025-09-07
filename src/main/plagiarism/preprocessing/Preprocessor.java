package plagiarism.preprocessing;

import plagiarism.model.Document;
import java.util.*;

public class Preprocessor {
    public static Document process(String filePath) throws Exception {
        String raw = FileLoader.loadFile(filePath);
        String norm = TextCleaner.normalize(raw);
        List<String> tokens = TextCleaner.tokenize(norm);

        Document d = new Document(UUID.randomUUID().toString(), filePath);
        d.setRawText(raw);
        d.setCleanedText(norm);
        d.setTokens(tokens);
        return d;
    }
}

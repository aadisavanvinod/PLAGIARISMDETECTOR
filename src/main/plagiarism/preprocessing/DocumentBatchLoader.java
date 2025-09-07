package plagiarism.preprocessing;

import java.io.File;
import java.util.*;
import plagiarism.model.Document;

public class DocumentBatchLoader {
    public static List<Document> loadFolder(String folderPath) throws Exception {
        File dir = new File(folderPath);
        if (!dir.isDirectory()) throw new IllegalArgumentException("Not a folder: " + folderPath);

        List<Document> out = new ArrayList<>();
        File[] files = dir.listFiles();
        if (files == null) return out;

        for (File f : files) {
            if (f.isFile()) {
                try {
                    out.add(Preprocessor.process(f.getAbsolutePath()));
                    System.out.println("Loaded: " + f.getName());
                } catch (Exception e) {
                    System.err.println("Skip " + f.getName() + " → " + e.getMessage());
                }
            }
        }
        return out;
    }
}

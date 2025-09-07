package plagiarism.preprocessing;

import java.util.*;
import java.util.stream.Collectors;

public class TextCleaner {
    // keep it tiny; you can load a file later
    private static final Set<String> STOP = Set.of("the","is","of","a","an","and","in","to","for","on","with","by","as","at","from");

    public static String normalize(String text) {
        if (text == null) return "";
        return text
            .toLowerCase()
            .replaceAll("[^a-z0-9\\s]", " ")
            .replaceAll("\\s+", " ")
            .trim();
    }

    public static List<String> tokenize(String normalized) {
        if (normalized.isBlank()) return List.of();
        String[] parts = normalized.split("\\s+");
        return Arrays.stream(parts)
                .filter(t -> t.length() > 1 && !STOP.contains(t))
                .collect(Collectors.toList());
    }
}

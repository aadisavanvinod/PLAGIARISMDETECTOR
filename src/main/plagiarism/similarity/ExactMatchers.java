package plagiarism.similarity;

public class ExactMatchers {

    // KMP Algorithm for exact substring match percentage
    public static double kmpScore(String text1, String text2) {
        if (text1 == null || text2 == null || text1.isEmpty() || text2.isEmpty()) return 0.0;

        String shorter = text1.length() < text2.length() ? text1 : text2;
        String longer = text1.length() < text2.length() ? text2 : text1;

        int matches = 0;
        for (int i = 0; i <= longer.length() - shorter.length(); i++) {
            if (kmpMatch(longer.substring(i, i + shorter.length()), shorter)) {
                matches++;
            }
        }

        return (double) matches / Math.max(1, longer.length());
    }

    private static boolean kmpMatch(String text, String pattern) {
        int[] lps = computeLPS(pattern);
        int i = 0, j = 0;

        while (i < text.length()) {
            if (pattern.charAt(j) == text.charAt(i)) {
                i++; j++;
                if (j == pattern.length()) return true;
            } else {
                if (j != 0) j = lps[j - 1];
                else i++;
            }
        }
        return false;
    }

    private static int[] computeLPS(String pattern) {
        int[] lps = new int[pattern.length()];
        int len = 0, i = 1;

        while (i < pattern.length()) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                lps[i++] = ++len;
            } else {
                if (len != 0) len = lps[len - 1];
                else lps[i++] = 0;
            }
        }
        return lps;
    }

    // Rabin-Karp Algorithm for substring similarity
    public static double rabinKarpScore(String text1, String text2) {
        if (text1 == null || text2 == null || text1.isEmpty() || text2.isEmpty()) return 0.0;

        String shorter = text1.length() < text2.length() ? text1 : text2;
        String longer = text1.length() < text2.length() ? text2 : text1;

        int m = shorter.length();
        int n = longer.length();
        int prime = 101; // hashing base

        long shortHash = createHash(shorter, m, prime);
        long longHash = createHash(longer, m, prime);

        int matches = 0;
        for (int i = 0; i <= n - m; i++) {
            if (shortHash == longHash && longer.substring(i, i + m).equals(shorter)) {
                matches++;
            }
            if (i < n - m) {
                longHash = recalcHash(longer, i, i + m, longHash, m, prime);
            }
        }

        return (double) matches / Math.max(1, longer.length());
    }

    private static long createHash(String str, int len, int prime) {
        long hash = 0;
        for (int i = 0; i < len; i++) {
            hash += str.charAt(i) * Math.pow(prime, i);
        }
        return hash;
    }

    private static long recalcHash(String str, int oldIndex, int newIndex,
                                   long oldHash, int patternLen, int prime) {
        long newHash = oldHash - str.charAt(oldIndex);
        newHash /= prime;
        newHash += str.charAt(newIndex) * Math.pow(prime, patternLen - 1);
        return newHash;
    }
}

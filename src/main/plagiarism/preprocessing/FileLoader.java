package plagiarism.preprocessing;

import java.io.*;
import java.nio.file.*;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.poi.xwpf.extractor.XWPFWordExtractor;
import org.apache.poi.xwpf.usermodel.XWPFDocument;

public class FileLoader {
    public static String loadFile(String filePath) throws Exception {
        String p = filePath.toLowerCase();
        if (p.endsWith(".txt")) return Files.readString(Path.of(filePath));
        if (p.endsWith(".pdf")) return loadPdf(filePath);
        if (p.endsWith(".docx")) return loadDocx(filePath);
        throw new IllegalArgumentException("Unsupported file format: " + filePath);
    }

    private static String loadPdf(String filePath) throws IOException {
        try (PDDocument doc = PDDocument.load(new File(filePath))) {
            PDFTextStripper stripper = new PDFTextStripper();
            return stripper.getText(doc);
        }
    }

    private static String loadDocx(String filePath) throws IOException {
        try (FileInputStream fis = new FileInputStream(filePath);
             XWPFDocument document = new XWPFDocument(fis);
             XWPFWordExtractor extractor = new XWPFWordExtractor(document)) {
            return extractor.getText();
        }
    }
}


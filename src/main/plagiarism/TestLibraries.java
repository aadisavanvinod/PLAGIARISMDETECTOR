package plagiarism;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

// PDFBox imports
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

// Apache POI imports
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;

public class TestLibraries {
    public static void main(String[] args) {
        // Adjust paths to point to a sample PDF and DOCX in your project
        String pdfPath = "input_docs/sample.pdf";
        String docxPath = "input_docs/sample.docx";

        // ---- Test PDFBox ----
        try (PDDocument document = PDDocument.load(new File(pdfPath))) {
            PDFTextStripper pdfStripper = new PDFTextStripper();
            String text = pdfStripper.getText(document);
            System.out.println("✅ PDFBox is working! Extracted text from PDF:");
            System.out.println("-----------------------------------");
            System.out.println(text.substring(0, Math.min(300, text.length()))); // print first 300 chars
            System.out.println("-----------------------------------\n");
        } catch (IOException e) {
            System.err.println("❌ Error reading PDF: " + e.getMessage());
        }

        // ---- Test Apache POI ----
        try (FileInputStream fis = new FileInputStream(docxPath);
             XWPFDocument document = new XWPFDocument(fis)) {

            System.out.println("✅ Apache POI is working! Extracted text from DOCX:");
            System.out.println("-----------------------------------");
            for (XWPFParagraph para : document.getParagraphs()) {
                System.out.println(para.getText());
            }
            System.out.println("-----------------------------------");
        } catch (IOException e) {
            System.err.println("❌ Error reading DOCX: " + e.getMessage());
        }
    }
}

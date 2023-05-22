package ro.sodent;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import ro.sodent.constants.PageType;
import ro.sodent.data.DataProducer;
import ro.sodent.engine.PdfDataCollectorEngine;
import ro.sodent.generator.PdfPageGenerator;
import ro.sodent.utils.Utils;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class CatalogGenerator {

    public static void main(String [] args) throws IOException {

        Map<PageType, Integer> configs = Utils.configureAndConfirm();
        PdfPageGenerator generator = new PdfPageGenerator(new DataProducer(), configs);
        PDDocument document = new PDDocument();
        List<PDPage> generatedPages = generator.generatePdfPages(document);

        if (generatedPages != null) {
            // Save document to file
            document.save("CatalogSodent.pdf");

            // Close document
            document.close();
        }

        PdfDataCollectorEngine.deleteJpgFiles();
    }
}
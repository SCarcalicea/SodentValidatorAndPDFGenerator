package ro.sodent.page.generators;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import ro.sodent.constants.PdfConstants;
import ro.sodent.data.producer.BrandImagePathProducer;
import ro.sodent.data.producer.CoverImagePathProducer;
import ro.sodent.data.producer.DataProducer;
import ro.sodent.page.boxcontent.BrandRwoBox;
import ro.sodent.page.boxcontent.CoverRwoBox;
import ro.sodent.page.boxcontent.DummyRowBox;
import ro.sodent.page.boxcontent.GenericContentType;
import ro.sodent.utils.PDFUtils;

import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static ro.sodent.constants.PdfConstants.BLEED_SIZE;
import static ro.sodent.constants.PdfConstants.SODENT_GREEN;

public class CoverPageGenerator implements GenericPageGenerator {

    public List<PDPage> generatePdf(PDDocument document, int numberOfPages, DataProducer producer) throws IOException {

        // Generate content for each page
        List<PDPage> pages = new ArrayList<>();
        CoverImagePathProducer coverImagePathProducer = new CoverImagePathProducer();
        for (int i = 0; i < 2; i++) {

            // Create new page
            PDPage page = new PDPage(PDRectangle.A4);
            PDRectangle mediaBox = page.getMediaBox();
            PDRectangle bleedBox = new PDRectangle(
                    mediaBox.getLowerLeftX() - BLEED_SIZE,
                    mediaBox.getLowerLeftY() - BLEED_SIZE,
                    mediaBox.getWidth() + 2 * BLEED_SIZE,
                    mediaBox.getHeight() + 2 * BLEED_SIZE);
            page.setBleedBox(bleedBox);

            // Add page to document
            document.addPage(page);

            // Create content stream for page
            PDPageContentStream contentStream = new PDPageContentStream(document, page);
            CoverRwoBox coverRwoBox = new CoverRwoBox(document, contentStream, coverImagePathProducer);

            float width = page.getMediaBox().getWidth();
            float height = page.getMediaBox().getHeight();

            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, coverRwoBox, 0, 0, width, height, Color.WHITE, 1);

            contentStream.close();
            pages.add(page);

        }
        return pages;
    }
}
package ro.sodent.configuration;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import ro.sodent.utils.PDFUtils;

import java.awt.*;
import java.io.IOException;

public class FourProductsPage {
    public static void generatePdf() throws IOException {
        // Create new PDF document
        PDDocument document = new PDDocument();

        // Generate content for each page
        for (int i = 0; i < 10; i++) {
            // Create new page
            PDPage page = new PDPage(PDRectangle.A4);

            // Add page to document
            document.addPage(page);

            // Create content stream for page
            PDPageContentStream contentStream = new PDPageContentStream(document, page);

            // Header and Footer information
            float headerAndFooterHeight = 50;

            // Boxes coordinates
            float boxSpacing = 20;
            float distanceFromLeft = 30;
            float distanceFromTop = headerAndFooterHeight + boxSpacing;
            float boxWidth = page.getMediaBox().getWidth() - (2 * distanceFromLeft);
            float boxHeight = (page.getMediaBox().getHeight() - (2 * headerAndFooterHeight + 5 * boxSpacing) ) / 4;

            // Draw first product box
            PDFUtils.drawRectangleAtPosition(contentStream, distanceFromLeft, distanceFromTop, boxWidth, boxHeight, Color.LIGHT_GRAY, document);

            // Draw second product box
            float distanceFromTopSecond = distanceFromTop + boxHeight + boxSpacing;
            PDFUtils.drawRectangleAtPosition(contentStream, distanceFromLeft, distanceFromTopSecond, boxWidth, boxHeight, Color.LIGHT_GRAY, document);

            // Draw third product box
            float distanceFromTopThird = distanceFromTopSecond + boxHeight + boxSpacing;
            PDFUtils.drawRectangleAtPosition(contentStream, distanceFromLeft, distanceFromTopThird, boxWidth, boxHeight, Color.LIGHT_GRAY, document);

            // Draw third product box
            float distanceFromTopFourth = distanceFromTopThird + boxHeight + boxSpacing;
            PDFUtils.drawRectangleAtPosition(contentStream, distanceFromLeft, distanceFromTopFourth, boxWidth, boxHeight, Color.LIGHT_GRAY, document);

            // Draw header
            PDFUtils.drawHeader(document, contentStream, page, headerAndFooterHeight);

            // Draw footer
            PDFUtils.drawFooter(document, contentStream, headerAndFooterHeight, String.valueOf(i + 1));

            contentStream.close();
        }

        for (PDPage page : document.getPages()) {
            PDRectangle mediaBox = page.getMediaBox();
            float bleed = 2; // 2mm bleed
            PDRectangle bleedBox = new PDRectangle(
                    mediaBox.getLowerLeftX() - bleed,
                    mediaBox.getLowerLeftY() - bleed,
                    mediaBox.getWidth() + 2 * bleed,
                    mediaBox.getHeight() + 2 * bleed);
            page.setBleedBox(bleedBox);
        }

        // Save document to file
        document.save("output.pdf");

        // Close document
        document.close();
    }
}
package ro.sodent.configuration;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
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
            page.setMediaBox(new PDRectangle(8.5f * 72, 11f * 72));
            page.setCropBox(new PDRectangle(8.5f * 72, 11f * 72));
            page.setUserUnit(1/300f);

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
            PDFUtils.drawRectangleAtPosition(contentStream, distanceFromLeft, distanceFromTop, boxWidth, boxHeight, Color.LIGHT_GRAY);

            // Draw second product box
            float distanceFromTopSecond = distanceFromTop + boxHeight + boxSpacing;
            PDFUtils.drawRectangleAtPosition(contentStream, distanceFromLeft, distanceFromTopSecond, boxWidth, boxHeight, Color.LIGHT_GRAY);

            // Draw third product box
            float distanceFromTopThird = distanceFromTopSecond + boxHeight + boxSpacing;
            PDFUtils.drawRectangleAtPosition(contentStream, distanceFromLeft, distanceFromTopThird, boxWidth, boxHeight, Color.LIGHT_GRAY);

            // Draw third product box
            float distanceFromTopFourth = distanceFromTopThird + boxHeight + boxSpacing;
            PDFUtils.drawRectangleAtPosition(contentStream, distanceFromLeft, distanceFromTopFourth, boxWidth, boxHeight, Color.LIGHT_GRAY);

            // Draw header
            PDFUtils.drawHeader(document, contentStream, page, headerAndFooterHeight);

            // Draw footer
            PDFUtils.drawFooter(document, contentStream, headerAndFooterHeight, String.valueOf(i + 1));

            contentStream.close();
        }

        // Save document to file
        document.save("output.pdf");

        // Close document
        document.close();
    }
}
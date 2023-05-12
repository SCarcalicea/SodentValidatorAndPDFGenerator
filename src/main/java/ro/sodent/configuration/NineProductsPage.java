package ro.sodent.configuration;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import ro.sodent.constants.PdfConstants;
import ro.sodent.utils.PDFUtils;

import java.awt.*;
import java.io.IOException;

public class NineProductsPage {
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

            // Boxes coordinates
            float distanceFromTop = PdfConstants.IMAGE_HEIGHT + PdfConstants.BOX_SPACING;
            float boxWidth = page.getMediaBox().getWidth() - (2 * PdfConstants.EDGE_SPACING);
            float boxHeight = (page.getMediaBox().getHeight() - (2 * PdfConstants.IMAGE_HEIGHT + 5 * PdfConstants.BOX_SPACING) ) / 4;

            // Draw first product box
            PDFUtils.drawMultipleRectangleStartingAtPosition(contentStream, PdfConstants.EDGE_SPACING, distanceFromTop, boxWidth, boxHeight, Color.LIGHT_GRAY, 3, document);

            // Draw second product box
            float distanceFromTopSecond = distanceFromTop + boxHeight + PdfConstants.BOX_SPACING;
            PDFUtils.drawMultipleRectangleStartingAtPosition(contentStream, PdfConstants.EDGE_SPACING, distanceFromTopSecond, boxWidth, boxHeight, Color.LIGHT_GRAY, 3, document);

            // Draw third product box
            float distanceFromTopThird = distanceFromTopSecond + boxHeight + PdfConstants.BOX_SPACING;
            PDFUtils.drawMultipleRectangleStartingAtPosition(contentStream, PdfConstants.EDGE_SPACING, distanceFromTopThird, boxWidth, boxHeight, Color.LIGHT_GRAY, 3, document);

            // Draw third product box
            float distanceFromTopFourth = distanceFromTopThird + boxHeight + PdfConstants.BOX_SPACING;
            PDFUtils.drawMultipleRectangleStartingAtPosition(contentStream, PdfConstants.EDGE_SPACING, distanceFromTopFourth, boxWidth, boxHeight, Color.LIGHT_GRAY, 3, document);

            // Draw header
            PDFUtils.drawHeader(document, contentStream, page, PdfConstants.IMAGE_HEIGHT);

            // Draw footer
            PDFUtils.drawFooter(document, contentStream, PdfConstants.IMAGE_HEIGHT, String.valueOf(i + 1));

            contentStream.close();
        }

        // Save document to file
        document.save("output.pdf");

        // Close document
        document.close();
    }
}
package ro.sodent.configuration;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import ro.sodent.configuration.contents.TypeThreeContent;
import ro.sodent.constants.PdfConstants;
import ro.sodent.datamodel.PdfProduct;
import ro.sodent.utils.PDFUtils;

import java.awt.*;
import java.io.IOException;

public class ThreeProductsPage {
    public static void generatePdf() throws IOException {
        // Create new PDF document
        PDDocument document = new PDDocument();

        // Generate content for each page
        for (int i = 0; i < 1; i++) {
            // Create new page
            PDPage page = new PDPage(PDRectangle.A4);
            PDRectangle mediaBox = page.getMediaBox();
            float bleed = 2; // 2mm bleed
            PDRectangle bleedBox = new PDRectangle(
                    mediaBox.getLowerLeftX() - bleed,
                    mediaBox.getLowerLeftY() - bleed,
                    mediaBox.getWidth() + 2 * bleed,
                    mediaBox.getHeight() + 2 * bleed);
            page.setBleedBox(bleedBox);

            // Add page to document
            document.addPage(page);

            PdfProduct product = PdfProduct.builder()
                    .brandImagePath("brandImage.png")
                    .discountPercentage("-20%")
                    .imagePath("produs.png")
                    .productNameLine1("Denumire linia numarul 1")
                    .productNameLine2("Denumire linia numarul 2")
                    .productDescLine1("Descriere linia numarul 1")
                    .productDescLine2("Descriere linia numarul 2")
                    .strikeThroughPrice("12345 Lei")
                    .fullPrice("12344 Lei")
                    .build();

            // Create content stream for page
            PDPageContentStream contentStream = new PDPageContentStream(document, page);
            TypeThreeContent typeThreeContent = new TypeThreeContent(document, contentStream, product);

            // Header and Footer information
            float headerAndFooterHeight = PdfConstants.IMAGE_HEIGHT;

            // Boxes coordinates
            float distanceFromTop = headerAndFooterHeight + PdfConstants.VERTICAL_BOX_SPACING;
            float boxWidth = page.getMediaBox().getWidth() - (2 * PdfConstants.EDGE_SPACING);
            float boxHeight = (page.getMediaBox().getHeight() - (2 * headerAndFooterHeight + 4 * PdfConstants.VERTICAL_BOX_SPACING) ) / 3;

            // Draw first product box
//            PDFUtils.drawRectangleAtPosition(contentStream, distanceFromLeft, distanceFromTop, boxWidth, boxHeight, Color.LIGHT_GRAY, document);
            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, typeThreeContent, PdfConstants.EDGE_SPACING, distanceFromTop, boxWidth, boxHeight, Color.LIGHT_GRAY, 1);

            // Draw second product box
            float distanceFromTopSecond = distanceFromTop + boxHeight + PdfConstants.VERTICAL_BOX_SPACING;
//            PDFUtils.drawRectangleAtPosition(contentStream, distanceFromLeft, distanceFromTopSecond, boxWidth, boxHeight, Color.LIGHT_GRAY, document);
            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, typeThreeContent, PdfConstants.EDGE_SPACING, distanceFromTopSecond, boxWidth, boxHeight, Color.LIGHT_GRAY, 1);

            // Draw third product box
            float distanceFromTopThird = distanceFromTopSecond + boxHeight + PdfConstants.VERTICAL_BOX_SPACING;
//            PDFUtils.drawRectangleAtPosition(contentStream, distanceFromLeft, distanceFromTopThird, boxWidth, boxHeight, Color.LIGHT_GRAY, document);
            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, typeThreeContent, PdfConstants.EDGE_SPACING, distanceFromTopThird, boxWidth, boxHeight, Color.LIGHT_GRAY, 1);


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
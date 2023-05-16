package ro.sodent.configuration;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDTrueTypeFont;
import ro.sodent.configuration.contents.TypeOneContent;
import ro.sodent.configuration.contents.TypeThreeContent;
import ro.sodent.configuration.contents.TypeTwoContent;
import ro.sodent.constants.PdfConstants;
import ro.sodent.datamodel.PdfProduct;
import ro.sodent.utils.PDFUtils;

import java.awt.*;
import java.io.File;
import java.io.IOException;

public class NineProductsPage {
    public static void generatePdf() throws IOException {
        // Create new PDF document
        PDDocument document = new PDDocument();

        // Generate content for each page
        for (int i = 0; i < 1; i++) {

            // Create new page
            PDPage page = new PDPage(PDRectangle.A4);

            // Add page to document
            document.addPage(page);

            // Create content stream for page
            PDPageContentStream contentStream = new PDPageContentStream(document, page);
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

            TypeOneContent typeOneContent = new TypeOneContent(document, contentStream, product);
            TypeTwoContent typeTwoContent = new TypeTwoContent(document, contentStream, product);
            TypeThreeContent typeThreeContent = new TypeThreeContent(document, contentStream, product);

            // Boxes coordinates
            float distanceFromTop = PdfConstants.IMAGE_HEIGHT + PdfConstants.VERTICAL_BOX_SPACING;
            float boxWidth = page.getMediaBox().getWidth() - (2 * PdfConstants.EDGE_SPACING);
            float boxHeight = (page.getMediaBox().getHeight() - (2 * PdfConstants.IMAGE_HEIGHT + 5 * PdfConstants.VERTICAL_BOX_SPACING) ) / 4;

            // Draw first product box
//            PDFUtils.drawMultipleRectangleStartingAtPosition(contentStream, PdfConstants.EDGE_SPACING, distanceFromTop, boxWidth, boxHeight, Color.LIGHT_GRAY, 3, document);
            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, typeOneContent, PdfConstants.EDGE_SPACING, distanceFromTop, boxWidth, boxHeight, Color.LIGHT_GRAY, 3);

            // Draw second product box
            float distanceFromTopSecond = distanceFromTop + boxHeight + PdfConstants.VERTICAL_BOX_SPACING;
//            PDFUtils.drawMultipleRectangleStartingAtPosition(contentStream, PdfConstants.EDGE_SPACING, distanceFromTopSecond, boxWidth, boxHeight, Color.LIGHT_GRAY, 3, document);
//            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, typeOneContent, PdfConstants.EDGE_SPACING, distanceFromTopSecond, boxWidth, boxHeight, Color.LIGHT_GRAY, 3);
            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, typeTwoContent, PdfConstants.EDGE_SPACING, distanceFromTopSecond, boxWidth, boxHeight, Color.LIGHT_GRAY, 2);

            // Draw third product box
            float distanceFromTopThird = distanceFromTopSecond + boxHeight + PdfConstants.VERTICAL_BOX_SPACING;
//            PDFUtils.drawMultipleRectangleStartingAtPosition(contentStream, PdfConstants.EDGE_SPACING, distanceFromTopThird, boxWidth, boxHeight, Color.LIGHT_GRAY, 3, document);
//            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, typeOneContent, PdfConstants.EDGE_SPACING, distanceFromTopThird, boxWidth, boxHeight, Color.LIGHT_GRAY, 3);
            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, typeTwoContent, PdfConstants.EDGE_SPACING, distanceFromTopThird, boxWidth, boxHeight, Color.LIGHT_GRAY, 2);

            // Draw third product box
            float distanceFromTopFourth = distanceFromTopThird + boxHeight + PdfConstants.VERTICAL_BOX_SPACING;
//            PDFUtils.drawMultipleRectangleStartingAtPosition(contentStream, PdfConstants.EDGE_SPACING, distanceFromTopFourth, boxWidth, boxHeight, Color.LIGHT_GRAY, 3, document);
            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, typeOneContent, PdfConstants.EDGE_SPACING, distanceFromTopFourth, boxWidth, boxHeight, Color.LIGHT_GRAY, 3);

            // Draw header
            PDFUtils.drawHeader(document, contentStream, page, PdfConstants.IMAGE_HEIGHT);

            // Draw footer
            PDFUtils.drawFooter(document, contentStream, PdfConstants.IMAGE_HEIGHT, String.valueOf(i + 1));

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
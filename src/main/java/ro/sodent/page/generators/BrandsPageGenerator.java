package ro.sodent.page.generators;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import ro.sodent.constants.PdfConstants;
import ro.sodent.data.producer.BrandImagePathProducer;
import ro.sodent.data.producer.DataProducer;
import ro.sodent.page.boxcontent.BrandRwoBox;
import ro.sodent.page.boxcontent.DummyRowBox;
import ro.sodent.page.boxcontent.GenericContentType;
import ro.sodent.utils.PDFUtils;

import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static ro.sodent.constants.PdfConstants.BLEED_SIZE;
import static ro.sodent.constants.PdfConstants.SODENT_GREEN;

public class BrandsPageGenerator implements GenericPageGenerator {

    public List<PDPage> generatePdf(PDDocument document, int numberOfPages, DataProducer producer) throws IOException {

        // Generate content for each page
        List<PDPage> pages = new ArrayList<>();
        BrandImagePathProducer brandImagePathProducer = new BrandImagePathProducer();
        int numberOfItemsPerRow = 5;
        for (int i = 0; i < numberOfPages; i++) {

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
            BrandRwoBox brandRwoBox = new BrandRwoBox(document, contentStream, brandImagePathProducer);

            // Boxes coordinates
            float distanceFromTop = PdfConstants.LOGO_HEIGHT + PdfConstants.VERTICAL_BOX_SPACING;
            float boxWidth = page.getMediaBox().getWidth() - (2 * PdfConstants.EDGE_SPACING);
            float boxHeight = (page.getMediaBox().getHeight() - (2 * PdfConstants.LOGO_HEIGHT + 5 * PdfConstants.VERTICAL_BOX_SPACING) ) / 10;

            //BUG FIX: Compensate for the bug where the first box has the border a little wider.
            GenericContentType dummyRowBox = new DummyRowBox(document, contentStream, producer);
            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, dummyRowBox,  5000, 5000, boxWidth, boxHeight, SODENT_GREEN, 1);

            // Draw first product box
            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, brandRwoBox, PdfConstants.EDGE_SPACING, distanceFromTop, boxWidth, boxHeight, Color.WHITE, numberOfItemsPerRow);

            // Draw second product box
            float distanceFromTopSecond = distanceFromTop + boxHeight + PdfConstants.HORIZONTAL_BOX_SPACING;
            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, brandRwoBox, PdfConstants.EDGE_SPACING, distanceFromTopSecond, boxWidth, boxHeight, Color.WHITE, numberOfItemsPerRow);

            // Draw third product box
            float distanceFromTopThird = distanceFromTopSecond + boxHeight + PdfConstants.HORIZONTAL_BOX_SPACING;
            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, brandRwoBox, PdfConstants.EDGE_SPACING, distanceFromTopThird, boxWidth, boxHeight, Color.WHITE, numberOfItemsPerRow);

            // Draw fourth product box
            float distanceFromTopFourth = distanceFromTopThird + boxHeight + PdfConstants.HORIZONTAL_BOX_SPACING;
            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, brandRwoBox, PdfConstants.EDGE_SPACING, distanceFromTopFourth, boxWidth, boxHeight, Color.WHITE, numberOfItemsPerRow);

            // Draw fifth product box
            float distanceFromTopFift = distanceFromTopFourth + boxHeight + PdfConstants.HORIZONTAL_BOX_SPACING;
            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, brandRwoBox, PdfConstants.EDGE_SPACING, distanceFromTopFift, boxWidth, boxHeight, Color.WHITE, numberOfItemsPerRow);

            // Draw fifth product box
            float distanceFromTopSixth = distanceFromTopFift + boxHeight + PdfConstants.HORIZONTAL_BOX_SPACING;
            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, brandRwoBox, PdfConstants.EDGE_SPACING, distanceFromTopSixth, boxWidth, boxHeight, Color.WHITE, numberOfItemsPerRow);

            // Draw fifth product box
            float distanceFromTopSeventh = distanceFromTopSixth + boxHeight + PdfConstants.HORIZONTAL_BOX_SPACING;
            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, brandRwoBox, PdfConstants.EDGE_SPACING, distanceFromTopSeventh, boxWidth, boxHeight, Color.WHITE, numberOfItemsPerRow);

            // Draw fifth product box
            float distanceFromTopEight = distanceFromTopSeventh + boxHeight + PdfConstants.HORIZONTAL_BOX_SPACING;
            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, brandRwoBox, PdfConstants.EDGE_SPACING, distanceFromTopEight, boxWidth, boxHeight, Color.WHITE, numberOfItemsPerRow);

            // Draw fifth product box
            float distanceFromTopNine = distanceFromTopEight + boxHeight + PdfConstants.HORIZONTAL_BOX_SPACING;
            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, brandRwoBox, PdfConstants.EDGE_SPACING, distanceFromTopNine, boxWidth, boxHeight, Color.WHITE, numberOfItemsPerRow);

            // Draw fifth product box
            float distanceFromTopTen = distanceFromTopNine + boxHeight + PdfConstants.HORIZONTAL_BOX_SPACING;
            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, brandRwoBox, PdfConstants.EDGE_SPACING, distanceFromTopTen, boxWidth, boxHeight, Color.WHITE, numberOfItemsPerRow);

            // Draw header
            PDFUtils.drawHeader(document, contentStream, page, PdfConstants.HEADER_FOOTER_HEIGHT);

            // Draw footer
            PDFUtils.drawFooter(document, contentStream, PdfConstants.HEADER_FOOTER_HEIGHT, String.valueOf(i + 1));

            contentStream.close();
            pages.add(page);

            if (!brandRwoBox.hasItemsForOneMorePage()) {
                break;
            }
        }
        return pages;
    }
}
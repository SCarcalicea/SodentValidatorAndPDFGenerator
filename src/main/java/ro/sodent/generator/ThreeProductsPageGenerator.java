package ro.sodent.generator;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import ro.sodent.configuration.contents.DummyRowBox;
import ro.sodent.configuration.contents.GenericContentType;
import ro.sodent.configuration.contents.OneRowBox;
import ro.sodent.constants.PdfConstants;
import ro.sodent.data.DataProducer;
import ro.sodent.utils.PDFUtils;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static ro.sodent.constants.PdfConstants.BLEED_SIZE;
import static ro.sodent.constants.PdfConstants.SODENT_GREEN;

public class ThreeProductsPageGenerator implements GenericPageGenerator {
    public List<PDPage> generatePdf(PDDocument document, int numberOfPages, DataProducer producer) throws IOException {

        // Generate content for each page
        List<PDPage> pages = new ArrayList<>();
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
            GenericContentType oneRowBox = new OneRowBox(document, contentStream, producer);

            // Header and Footer information
            float headerAndFooterHeight = PdfConstants.HEADER_FOOTER_HEIGHT;

            // Boxes coordinates
            float distanceFromTop = headerAndFooterHeight + PdfConstants.VERTICAL_BOX_SPACING;
            float boxWidth = page.getMediaBox().getWidth() - (2 * PdfConstants.EDGE_SPACING);
            float boxHeight = (page.getMediaBox().getHeight() - (2 * headerAndFooterHeight + 4 * PdfConstants.VERTICAL_BOX_SPACING) ) / 3;

            //BUG FIX: Compensate for the bug where the first box has the border a little wider.
            GenericContentType dummyRowBox = new DummyRowBox(document, contentStream, producer);
            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, dummyRowBox,  5000, 5000, boxWidth, boxHeight, SODENT_GREEN, 1);

            // Draw first product box
            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, oneRowBox, PdfConstants.EDGE_SPACING, distanceFromTop, boxWidth, boxHeight, SODENT_GREEN, 1);

            // Draw second product box
            float distanceFromTopSecond = distanceFromTop + boxHeight + PdfConstants.VERTICAL_BOX_SPACING;
            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, oneRowBox, PdfConstants.EDGE_SPACING, distanceFromTopSecond, boxWidth, boxHeight, SODENT_GREEN, 1);

            // Draw third product box
            float distanceFromTopThird = distanceFromTopSecond + boxHeight + PdfConstants.VERTICAL_BOX_SPACING;
            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, oneRowBox, PdfConstants.EDGE_SPACING, distanceFromTopThird, boxWidth, boxHeight, SODENT_GREEN, 1);

            // Draw header
            PDFUtils.drawHeader(document, contentStream, page, headerAndFooterHeight);

            // Draw footer
            PDFUtils.drawFooter(document, contentStream, headerAndFooterHeight, String.valueOf(i + 1));

            contentStream.close();

            pages.add(page);
        }
        return pages;
    }
}
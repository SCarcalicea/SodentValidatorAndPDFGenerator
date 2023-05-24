package ro.sodent.generator;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import ro.sodent.configuration.contents.DummyRowBox;
import ro.sodent.configuration.contents.GenericContentType;
import ro.sodent.configuration.contents.OneThirdRowBox;
import ro.sodent.configuration.contents.TwoThirdRowBox;
import ro.sodent.data.DataProducer;
import ro.sodent.utils.PDFUtils;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static ro.sodent.constants.PdfConstants.*;

public class EightProductsPageGenerator implements GenericPageGenerator {
    public List<PDPage> generatePdf(PDDocument document, int numberOfPages, DataProducer producer) throws IOException {

        // Generate content for each page
        List<PDPage> pages = new ArrayList<>();
        for (int i = 0; i < numberOfPages; i++) {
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

            // Create content stream for page
            PDPageContentStream contentStream = new PDPageContentStream(document, page);
            GenericContentType oneThirdRowBox = new OneThirdRowBox(document, contentStream, producer);
            GenericContentType twoThirdRowBox = new TwoThirdRowBox(document, contentStream, producer);

            // Header and Footer information
            float headerAndFooterHeight = HEADER_FOOTER_HEIGHT;

            // Boxes coordinates
            float distanceFromTop = headerAndFooterHeight + HORIZONTAL_BOX_SPACING;
            float boxWidth = page.getMediaBox().getWidth() - EDGE_SPACING * 2;
            float boxHeight = (page.getMediaBox().getHeight() - (2 * headerAndFooterHeight + 5 * HORIZONTAL_BOX_SPACING) ) / 4;

            //BUG FIX: Compensate for the bug where the first box has the border a little wider.
            GenericContentType dummyRowBox = new DummyRowBox(document, contentStream, producer);
            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, dummyRowBox,  5000, 5000, boxWidth, boxHeight, SODENT_GREEN, 1);

            // Draw first product box
            PDFUtils.drawTwoUnevenBoxes(document, contentStream, oneThirdRowBox, twoThirdRowBox, EDGE_SPACING, distanceFromTop, boxWidth, boxHeight, SODENT_GREEN, 3, false);

            // Draw second product box
            float distanceFromTopSecond = distanceFromTop + boxHeight + HORIZONTAL_BOX_SPACING;
            PDFUtils.drawTwoUnevenBoxes(document, contentStream, oneThirdRowBox, twoThirdRowBox, EDGE_SPACING, distanceFromTopSecond, boxWidth, boxHeight, SODENT_GREEN, 3, true);

            // Draw third product box
            float distanceFromTopThird = distanceFromTopSecond + boxHeight + HORIZONTAL_BOX_SPACING;
            PDFUtils.drawTwoUnevenBoxes(document, contentStream, oneThirdRowBox, twoThirdRowBox, EDGE_SPACING, distanceFromTopThird, boxWidth, boxHeight, SODENT_GREEN, 3, false);

            // Draw third product box
            float distanceFromTopFourth = distanceFromTopThird + boxHeight + HORIZONTAL_BOX_SPACING;
            PDFUtils.drawTwoUnevenBoxes(document, contentStream, oneThirdRowBox, twoThirdRowBox, EDGE_SPACING, distanceFromTopFourth, boxWidth, boxHeight, SODENT_GREEN, 3, true);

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
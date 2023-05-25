package ro.sodent.testpage;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import ro.sodent.constants.PdfConstants;
import ro.sodent.data.producer.DataProducer;
import ro.sodent.page.boxcontent.*;
import ro.sodent.utils.PDFUtils;

import java.io.IOException;

import static ro.sodent.constants.PdfConstants.BLEED_SIZE;
import static ro.sodent.constants.PdfConstants.SODENT_GREEN;

public class NewModelTestClass {

        public static void generatePdf() throws IOException {
            // Create new PDF document
            PDDocument document = new PDDocument();

            // Generate content for each page
            for (int i = 0; i < 1; i++) {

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

                // TODO: Extract dummy data producer to a separate class in order to reuse it in other places.
                DataProducer dataProducer = new DataProducer();
                GenericContentType dummyRowBox = new ComplexHalfRowBox(document, contentStream, dataProducer);

                // Boxes coordinates
                float distanceFromTop = PdfConstants.LOGO_HEIGHT + PdfConstants.VERTICAL_BOX_SPACING;
                float boxWidth = page.getMediaBox().getWidth() - (2 * PdfConstants.EDGE_SPACING);
                float boxHeight = (page.getMediaBox().getHeight() - (2 * PdfConstants.LOGO_HEIGHT + 5 * PdfConstants.VERTICAL_BOX_SPACING) ) / 4;

                //BUG FIX: Compensate for the bug where the first box has the border a little wider.
                PDFUtils.drawMultipleRectangleWithContent(document, contentStream, dummyRowBox,  5000, 5000, boxWidth, boxHeight, SODENT_GREEN, 1);

                // Draw first product box
                PDFUtils.drawMultipleRectangleWithContent(document, contentStream, dummyRowBox, PdfConstants.EDGE_SPACING, distanceFromTop, boxWidth, boxHeight, SODENT_GREEN, 3);

                // Draw second product box
                float distanceFromTopSecond = distanceFromTop + boxHeight + PdfConstants.VERTICAL_BOX_SPACING;
                PDFUtils.drawMultipleRectangleWithContent(document, contentStream, dummyRowBox, PdfConstants.EDGE_SPACING, distanceFromTopSecond, boxWidth, boxHeight, SODENT_GREEN, 2);

                // Draw third product box
                float distanceFromTopThird = distanceFromTopSecond + boxHeight + PdfConstants.VERTICAL_BOX_SPACING;
                PDFUtils.drawMultipleRectangleWithContent(document, contentStream, dummyRowBox, PdfConstants.EDGE_SPACING, distanceFromTopThird, boxWidth, boxHeight, SODENT_GREEN, 2);

                // Draw third product box
                float distanceFromTopFourth = distanceFromTopThird + boxHeight + PdfConstants.VERTICAL_BOX_SPACING;
                PDFUtils.drawMultipleRectangleWithContent(document, contentStream, dummyRowBox, PdfConstants.EDGE_SPACING, distanceFromTopFourth, boxWidth, boxHeight, SODENT_GREEN, 3);

                // Draw header
                PDFUtils.drawHeader(document, contentStream, page, PdfConstants.HEADER_FOOTER_HEIGHT);

                // Draw footer
                PDFUtils.drawFooter(document, contentStream, PdfConstants.HEADER_FOOTER_HEIGHT, String.valueOf(i + 1));

                contentStream.close();
            }

            // Save document to file
            document.save("output.pdf");

            // Close document
            document.close();
        }
    }
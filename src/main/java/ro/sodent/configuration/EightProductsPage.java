//package ro.sodent.configuration;
//
//import org.apache.pdfbox.pdmodel.PDDocument;
//import org.apache.pdfbox.pdmodel.PDPage;
//import org.apache.pdfbox.pdmodel.PDPageContentStream;
//import org.apache.pdfbox.pdmodel.common.PDRectangle;
//import ro.sodent.configuration.contents.OneThirdRowBox;
//import ro.sodent.configuration.contents.TwoThirdRowBox;
//import ro.sodent.datamodel.PdfProduct;
//import ro.sodent.utils.PDFUtils;
//
//import java.io.IOException;
//
//import static ro.sodent.constants.PdfConstants.*;
//
//public class EightProductsPage {
//    public static void generatePdf() throws IOException {
//        // Create new PDF document
//        PDDocument document = new PDDocument();
//
//        // Generate content for each page
//        for (int i = 0; i < 1; i++) {
//            // Create new page
//            PDPage page = new PDPage(PDRectangle.A4);
//            PDRectangle mediaBox = page.getMediaBox();
//            float bleed = 2; // 2mm bleed
//            PDRectangle bleedBox = new PDRectangle(
//                    mediaBox.getLowerLeftX() - bleed,
//                    mediaBox.getLowerLeftY() - bleed,
//                    mediaBox.getWidth() + 2 * bleed,
//                    mediaBox.getHeight() + 2 * bleed);
//            page.setBleedBox(bleedBox);
//
//            // Add page to document
//            document.addPage(page);
//
//            // Create content stream for page
//            PDPageContentStream contentStream = new PDPageContentStream(document, page);
//            PdfProduct product = PdfProduct.builder()
//                    .brandImagePath("/base_images/brandImage.png")
//                    .discountPercentage("-20%")
//                    .imagePath("/base_images/patrate_mici_1.jpg")
//                    .productNameLine1("Denumire linia numarul 1")
//                    .productNameLine2("Denumire linia numarul 2")
//                    .productDescLine1("Descriere linia numarul 1")
//                    .productDescLine2("Descriere linia numarul 2")
//                    .strikeThroughPrice("12345")
//                    .fullPrice("12344")
//                    .build();
//
//
//            OneThirdRowBox oneThirdRowBox = new OneThirdRowBox(document, contentStream, product);
//            TwoThirdRowBox twoThirdRowBox = new TwoThirdRowBox(document, contentStream, product);
//
//            // Header and Footer information
//            float headerAndFooterHeight = HEADER_FOOTER_HEIGHT;
//
//            // Boxes coordinates
//            float distanceFromTop = headerAndFooterHeight + HORIZONTAL_BOX_SPACING;
//            float boxWidth = page.getMediaBox().getWidth() - EDGE_SPACING * 2;
//            float boxHeight = (page.getMediaBox().getHeight() - (2 * headerAndFooterHeight + 5 * HORIZONTAL_BOX_SPACING) ) / 4;
//
//            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, oneThirdRowBox,  5000, 5000, boxWidth, boxHeight, SODENT_GREEN, 1);
//
//            // Draw first product box
////            PDFUtils.drawRectangleAtPosition(contentStream, distanceFromLeft, distanceFromTop, boxWidth, boxHeight, Color.LIGHT_GRAY, document);
//            PDFUtils.drawTwoUnevenBoxes(document, contentStream, oneThirdRowBox, twoThirdRowBox, EDGE_SPACING, distanceFromTop, boxWidth, boxHeight, SODENT_GREEN, 3, false);
//
//            // Draw second product box
//            float distanceFromTopSecond = distanceFromTop + boxHeight + HORIZONTAL_BOX_SPACING;
////            PDFUtils.drawRectangleAtPosition(contentStream, EDGE_SPACING, distanceFromTopSecond, boxWidth, boxHeight, Color.LIGHT_GRAY, document);
//            PDFUtils.drawTwoUnevenBoxes(document, contentStream, oneThirdRowBox, twoThirdRowBox, EDGE_SPACING, distanceFromTopSecond, boxWidth, boxHeight, SODENT_GREEN, 3, true);
//
//            // Draw third product box
//            float distanceFromTopThird = distanceFromTopSecond + boxHeight + HORIZONTAL_BOX_SPACING;
////            PDFUtils.drawRectangleAtPosition(contentStream, EDGE_SPACING, distanceFromTopThird, boxWidth, boxHeight, Color.LIGHT_GRAY, document);
//            PDFUtils.drawTwoUnevenBoxes(document, contentStream, oneThirdRowBox, twoThirdRowBox, EDGE_SPACING, distanceFromTopThird, boxWidth, boxHeight, SODENT_GREEN, 3, false);
//
//            // Draw third product box
//            float distanceFromTopFourth = distanceFromTopThird + boxHeight + HORIZONTAL_BOX_SPACING;
////            PDFUtils.drawRectangleAtPosition(contentStream, EDGE_SPACING, distanceFromTopFourth, boxWidth, boxHeight, Color.LIGHT_GRAY, document);
//            PDFUtils.drawTwoUnevenBoxes(document, contentStream, oneThirdRowBox, twoThirdRowBox, EDGE_SPACING, distanceFromTopFourth, boxWidth, boxHeight, SODENT_GREEN, 3, true);
//
//            // Draw header
//            PDFUtils.drawHeader(document, contentStream, page, headerAndFooterHeight);
//
//            // Draw footer
//            PDFUtils.drawFooter(document, contentStream, headerAndFooterHeight, String.valueOf(i + 1));
//
//            contentStream.close();
//        }
//
//        // Save document to file
//        document.save("output.pdf");
//
//        // Close document
//        document.close();
//    }
//}
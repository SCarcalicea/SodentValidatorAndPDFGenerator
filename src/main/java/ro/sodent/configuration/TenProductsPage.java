//package ro.sodent.configuration;
//
//import org.apache.pdfbox.pdmodel.PDDocument;
//import org.apache.pdfbox.pdmodel.PDPage;
//import org.apache.pdfbox.pdmodel.PDPageContentStream;
//import org.apache.pdfbox.pdmodel.common.PDRectangle;
//import ro.sodent.configuration.contents.HalfRowBox;
//import ro.sodent.configuration.contents.OneThirdRowBox;
//import ro.sodent.constants.PdfConstants;
//import ro.sodent.datamodel.PdfProduct;
//import ro.sodent.utils.PDFUtils;
//
//import java.io.IOException;
//
//import static ro.sodent.constants.PdfConstants.BLEED_SIZE;
//import static ro.sodent.constants.PdfConstants.SODENT_GREEN;
//
//public class TenProductsPage {
//    public static void generatePdf() throws IOException {
//        // Create new PDF document
//        PDDocument document = new PDDocument();
//
//        // Generate content for each page
//        for (int i = 0; i < 1; i++) {
//
//            // Create new page
//            PDPage page = new PDPage(PDRectangle.A4);
//            PDRectangle mediaBox = page.getMediaBox();
//            PDRectangle bleedBox = new PDRectangle(
//                    mediaBox.getLowerLeftX() - BLEED_SIZE,
//                    mediaBox.getLowerLeftY() - BLEED_SIZE,
//                    mediaBox.getWidth() + 2 * BLEED_SIZE,
//                    mediaBox.getHeight() + 2 * BLEED_SIZE);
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
//                    .imagePath("/base_images/patrate_mici_2.jpg")
//                    .productNameLine1("Denumire linia numarul 1")
//                    .productNameLine2("Denumire linia numarul 2")
//                    .productDescLine1("Descriere linia numarul 1")
//                    .productDescLine2("Descriere linia numarul 2")
//                    .strikeThroughPrice("12345")
//                    .fullPrice("12344")
//                    .build();
//
//            OneThirdRowBox oneThirdRowBox = new OneThirdRowBox(document, contentStream, product);
//            HalfRowBox halfRowBox = new HalfRowBox(document, contentStream, product);
//
//            // Boxes coordinates
//            float distanceFromTop = PdfConstants.LOGO_HEIGHT + PdfConstants.VERTICAL_BOX_SPACING;
//            float boxWidth = page.getMediaBox().getWidth() - (2 * PdfConstants.EDGE_SPACING);
//            float boxHeight = (page.getMediaBox().getHeight() - (2 * PdfConstants.LOGO_HEIGHT + 5 * PdfConstants.VERTICAL_BOX_SPACING) ) / 4;
//
//            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, oneThirdRowBox,  5000, 5000, boxWidth, boxHeight, SODENT_GREEN, 1);
//
//            // Draw first product box
////            PDFUtils.drawMultipleRectangleStartingAtPosition(contentStream, PdfConstants.EDGE_SPACING, distanceFromTop, boxWidth, boxHeight, Color.LIGHT_GRAY, 3, document);
//            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, oneThirdRowBox, PdfConstants.EDGE_SPACING, distanceFromTop, boxWidth, boxHeight, SODENT_GREEN, 3);
//
//            // Draw second product box
//            float distanceFromTopSecond = distanceFromTop + boxHeight + PdfConstants.VERTICAL_BOX_SPACING;
////            PDFUtils.drawMultipleRectangleStartingAtPosition(contentStream, PdfConstants.EDGE_SPACING, distanceFromTopSecond, boxWidth, boxHeight, Color.LIGHT_GRAY, 3, document);
////            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, typeOneContent, PdfConstants.EDGE_SPACING, distanceFromTopSecond, boxWidth, boxHeight, Color.LIGHT_GRAY, 3);
//            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, halfRowBox, PdfConstants.EDGE_SPACING, distanceFromTopSecond, boxWidth, boxHeight, SODENT_GREEN, 2);
//
//            // Draw third product box
//            float distanceFromTopThird = distanceFromTopSecond + boxHeight + PdfConstants.VERTICAL_BOX_SPACING;
////            PDFUtils.drawMultipleRectangleStartingAtPosition(contentStream, PdfConstants.EDGE_SPACING, distanceFromTopThird, boxWidth, boxHeight, Color.LIGHT_GRAY, 3, document);
////            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, typeOneContent, PdfConstants.EDGE_SPACING, distanceFromTopThird, boxWidth, boxHeight, Color.LIGHT_GRAY, 3);
//            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, halfRowBox, PdfConstants.EDGE_SPACING, distanceFromTopThird, boxWidth, boxHeight, SODENT_GREEN, 2);
//
//            // Draw third product box
//            float distanceFromTopFourth = distanceFromTopThird + boxHeight + PdfConstants.VERTICAL_BOX_SPACING;
////            PDFUtils.drawMultipleRectangleStartingAtPosition(contentStream, PdfConstants.EDGE_SPACING, distanceFromTopFourth, boxWidth, boxHeight, Color.LIGHT_GRAY, 3, document);
//            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, oneThirdRowBox, PdfConstants.EDGE_SPACING, distanceFromTopFourth, boxWidth, boxHeight, SODENT_GREEN, 3);
//
//            // Draw header
//            PDFUtils.drawHeader(document, contentStream, page, PdfConstants.HEADER_FOOTER_HEIGHT);
//
//            // Draw footer
//            PDFUtils.drawFooter(document, contentStream, PdfConstants.HEADER_FOOTER_HEIGHT, String.valueOf(i + 1));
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
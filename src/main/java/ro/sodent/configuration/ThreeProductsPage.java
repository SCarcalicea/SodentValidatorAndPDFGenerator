//package ro.sodent.configuration;
//
//import org.apache.pdfbox.pdmodel.PDDocument;
//import org.apache.pdfbox.pdmodel.PDPage;
//import org.apache.pdfbox.pdmodel.PDPageContentStream;
//import org.apache.pdfbox.pdmodel.common.PDRectangle;
//import ro.sodent.configuration.contents.OneRowBox;
//import ro.sodent.constants.PdfConstants;
//import ro.sodent.datamodel.PdfProduct;
//import ro.sodent.utils.PDFUtils;
//
//import java.io.IOException;
//
//import static ro.sodent.constants.PdfConstants.BLEED_SIZE;
//import static ro.sodent.constants.PdfConstants.SODENT_GREEN;
//
//public class ThreeProductsPage {
//    public static void generatePdf() throws IOException {
//        // Create new PDF document
//        PDDocument document = new PDDocument();
//
//        // Generate content for each page
//        for (int i = 0; i < 1; i++) {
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
//            PdfProduct product = PdfProduct.builder()
//                    .brandImagePath("/base_images/brandImage.png")
//                    .discountPercentage("-20%")
//                    .imagePath("/base_images/2_3_pe_pagina.jpg")
//                    .productNameLine1("Denumire linia numarul 1")
//                    .productNameLine2("Denumire linia numarul 2")
//                    .productDescLine1("Descriere linia numarul 1")
//                    .productDescLine2("Descriere linia numarul 2")
//                    .strikeThroughPrice("12345")
//                    .fullPrice("12344")
//                    .build();
//
//            // Create content stream for page
//            PDPageContentStream contentStream = new PDPageContentStream(document, page);
//            OneRowBox oneRowBox = new OneRowBox(document, contentStream, null);
//
//            // Header and Footer information
//            float headerAndFooterHeight = PdfConstants.HEADER_FOOTER_HEIGHT;
//
//            // Boxes coordinates
//            float distanceFromTop = headerAndFooterHeight + PdfConstants.VERTICAL_BOX_SPACING;
//            float boxWidth = page.getMediaBox().getWidth() - (2 * PdfConstants.EDGE_SPACING);
//            float boxHeight = (page.getMediaBox().getHeight() - (2 * headerAndFooterHeight + 4 * PdfConstants.VERTICAL_BOX_SPACING) ) / 3;
//
//            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, oneRowBox,  5000, 5000, boxWidth, boxHeight, SODENT_GREEN, 1);
//
//            // Draw first product box
////            PDFUtils.drawRectangleAtPosition(contentStream, distanceFromLeft, distanceFromTop, boxWidth, boxHeight, Color.LIGHT_GRAY, document);
//            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, oneRowBox, PdfConstants.EDGE_SPACING, distanceFromTop, boxWidth, boxHeight, SODENT_GREEN, 1);
//
//            // Draw second product box
//            float distanceFromTopSecond = distanceFromTop + boxHeight + PdfConstants.VERTICAL_BOX_SPACING;
////            PDFUtils.drawRectangleAtPosition(contentStream, distanceFromLeft, distanceFromTopSecond, boxWidth, boxHeight, Color.LIGHT_GRAY, document);
//            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, oneRowBox, PdfConstants.EDGE_SPACING, distanceFromTopSecond, boxWidth, boxHeight, SODENT_GREEN, 1);
//
//            // Draw third product box
//            float distanceFromTopThird = distanceFromTopSecond + boxHeight + PdfConstants.VERTICAL_BOX_SPACING;
////            PDFUtils.drawRectangleAtPosition(contentStream, distanceFromLeft, distanceFromTopThird, boxWidth, boxHeight, Color.LIGHT_GRAY, document);
//            PDFUtils.drawMultipleRectangleWithContent(document, contentStream, oneRowBox, PdfConstants.EDGE_SPACING, distanceFromTopThird, boxWidth, boxHeight, SODENT_GREEN, 1);
//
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
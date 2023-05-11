package ro.sodent.configuration.contents;

import org.apache.pdfbox.pdmodel.PDPageContentStream;
import ro.sodent.datamodel.Product;
import ro.sodent.utils.PDFUtils;

import java.awt.*;
import java.io.IOException;

import static ro.sodent.constants.PdfConstants.*;

public class NineProductsContentGenerator {

    public static void generateContentBox(Product product, float x, float y, float width, float height) {
        // Generate coordinates for the first line

        // Generate coordinates for the image

        // Generate coordinates for the product name Line_1

        // Generate coordinates for the product name Line_2

        // Generate coordinates for the product description Line_1

        // Generate coordinates for the product description Line_2
    }


    private void bottomLeftContent(PDPageContentStream contentStream, String text, float x, float y) throws IOException {
        PDFUtils.drawTextAtLocation(
                contentStream,
                text,
                x + TEXT_SPACING_5,
                y + TEXT_SPACING_5,
                PAGE_FONT_HELVETICA_BOLD,
                FONT_12,
                Color.BLACK);
    }

    private void bottomRightContent(PDPageContentStream contentStream, String text, float x, float y, float width) throws IOException {
        PDFUtils.drawTextAtLocation(contentStream,
                text,
                x + width - PDFUtils.textWidth(text, FONT_12) - TEXT_SPACING_10 - TEXT_SPACING_5,
                y + TEXT_SPACING_5,
                PAGE_FONT_HELVETICA_BOLD,
                FONT_12,
                Color.BLACK);
    }

    private void topLeftContent(PDPageContentStream contentStream, String text, float x, float y, float height) throws IOException {
        float textHeight = PDFUtils.textHeight(FONT_12, PAGE_FONT_HELVETICA_BOLD);
        PDFUtils.drawTextAtLocation(
                contentStream,
                text,
                x + TEXT_SPACING_5,
                y + height - textHeight,
                PAGE_FONT_HELVETICA_BOLD,
                FONT_12,
                Color.BLACK);
    }

    private void topRightContent(PDPageContentStream contentStream, String text, float x, float y, float width, float height) throws IOException {
        float textHeight = PDFUtils.textHeight(FONT_12, PAGE_FONT_HELVETICA_BOLD);
        PDFUtils.drawTextAtLocation(
                contentStream,
                text,
                x + width - PDFUtils.textWidth("Bottom Left", FONT_12) - TEXT_SPACING_10 - TEXT_SPACING_5,
                y + height - textHeight, PAGE_FONT_HELVETICA_BOLD,
                FONT_12,
                Color.BLACK);
    }


}
